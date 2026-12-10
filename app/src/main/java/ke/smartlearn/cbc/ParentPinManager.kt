package ke.smartlearn.cbc

import android.content.Context
import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import java.security.KeyStore
import java.security.MessageDigest
import javax.crypto.KeyGenerator
import javax.crypto.Mac
import javax.crypto.SecretKey
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.PBEKeySpec

/**
 * Stores a salted PIN verifier. The PIN itself is never persisted.
 * Android Keystore protects the HMAC key from extraction.
 */
object ParentPinManager {
    private const val PREFS = "parent_security"
    private const val SALT = "pin_salt"
    private const val VERIFIER = "pin_verifier"
    private const val KEY_ALIAS = "smartlearn_parent_pin_hmac"
    private const val ITERATIONS = 120_000

    fun hasPin(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        return prefs.contains(SALT) && prefs.contains(VERIFIER)
    }

    fun setPin(context: Context, pin: String) {
        require(pin.length in 4..8 && pin.all { it.isDigit() }) {
            "PIN must contain 4 to 8 digits."
        }
        val salt = ByteArray(16).also { java.security.SecureRandom().nextBytes(it) }
        val verifier = makeVerifier(pin, salt)
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        prefs.edit()
            .putString(SALT, Base64.encodeToString(salt, Base64.NO_WRAP))
            .putString(VERIFIER, Base64.encodeToString(verifier, Base64.NO_WRAP))
            .apply()
    }

    fun verifyPin(context: Context, pin: String): Boolean {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val saltText = prefs.getString(SALT, null) ?: return false
        val verifierText = prefs.getString(VERIFIER, null) ?: return false
        val salt = Base64.decode(saltText, Base64.NO_WRAP)
        val expected = Base64.decode(verifierText, Base64.NO_WRAP)
        val actual = makeVerifier(pin, salt)
        return MessageDigest.isEqual(expected, actual)
    }

    private fun makeVerifier(pin: String, salt: ByteArray): ByteArray {
        val spec = PBEKeySpec(pin.toCharArray(), salt, ITERATIONS, 256)
        val derived = try {
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
                .generateSecret(spec).encoded
        } finally {
            spec.clearPassword()
        }
        val key = getOrCreateKey()
        val mac = Mac.getInstance("HmacSHA256")
        mac.init(key)
        return mac.doFinal(derived)
    }

    private fun getOrCreateKey(): SecretKey {
        val keyStore = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (keyStore.getKey(KEY_ALIAS, null) as? SecretKey)?.let { return it }
        val generator = KeyGenerator.getInstance("HmacSHA256", "AndroidKeyStore")
        generator.init(
            KeyGenParameterSpec.Builder(
                KEY_ALIAS,
                KeyProperties.PURPOSE_SIGN or KeyProperties.PURPOSE_VERIFY
            ).setDigests(KeyProperties.DIGEST_SHA256).build()
        )
        return generator.generateKey()
    }
}
