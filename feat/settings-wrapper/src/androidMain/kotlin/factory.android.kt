import android.content.Context
import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings

private var settingsFactoryProvider: Settings.Factory? = null

actual var settingsFactory: Settings.Factory
    get() = settingsFactoryProvider
        ?: error("Settings Factory is not initialized. Call setupSettingsFactory(context) first.")
    set(value) {
        settingsFactoryProvider = value
    }

fun setupSettingsFactory(context: Context) {
    settingsFactory = SharedPreferencesSettings.Factory(context)
}