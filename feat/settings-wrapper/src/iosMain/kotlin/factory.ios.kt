import com.russhwolf.settings.NSUserDefaultsSettings
import com.russhwolf.settings.Settings

actual var settingsFactory: Settings.Factory = NSUserDefaultsSettings.Factory()