import java.io.File
import com.google.gson.JsonObject
import com.google.gson.JsonParser

fun main() {
    // 1. Locate the Chrome Preferences file (Update path for Mac/Linux if needed)
    val appData = System.getenv("LOCALAPPDATA")
    val prefFile = File("$appData\\Google\\Chrome\\User Data\\Default\\Preferences")
    
    if (!prefFile.exists()) {
        println("❌ Chrome Preferences file not found.")
        return
    }

    // 2. Parse the JSON file
    val jsonContent = prefFile.readText()
    val jsonObject = JsonParser.parseString(jsonContent).asJsonObject
    
    // 3. Navigate to the extensions branch
    val extensions = jsonObject.getAsJsonObject("extensions")?.getAsJsonObject("settings")
    
    // Target extension ID (Replace with your specific target ID)
    val targetExtensionId = "ghbmnnjiaekpmohnolffooieenmhngnz" 
    
    val targetExt = extensions?.getAsJsonObject(targetExtensionId)
    
    if (targetExt != null) {
        // Set state to 0 (Disabled)
        targetExt.addProperty("state", 0)
        
        // 4. Save the modified JSON back to the file
        prefFile.writeText(jsonObject.toString())
        println("✅ Extension $targetExtensionId has been disabled.")
        println("⚠️ Restart Chrome for changes to take effect.")
    } else {
        println("❌ Extension ID not found in preferences.")
    }
}
import java.io.IOException

fun main() {
    // The ID of the extension you want to disable
    val extensionId = "ghbmnnjiaekpmohnolffooieenmhngnz"
    
    // Registry command to add the extension to the blocklist
    val registryPath = """HKLM\SOFTWARE\Policies\Google\Chrome\ExtensionInstallBlocklist"""
    val command = "reg add \"$registryPath\" /v 1 /t REG_SZ /d \"$extensionId\" /f"
    
    try {
        // Execute the command via the system command prompt
        val process = Runtime.getRuntime().exec(arrayOf("cmd.exe", "/c", command))
        val exitCode = process.waitFor()
        
        if (exitCode == 0) {
            println("✅ Successfully added $extensionId to the Chrome blocklist registry.")
            println("⚠️ You must restart Chrome for this to take effect.")
        } else {
            println("❌ Failed to update registry. Ensure you are running this script as Administrator.")
        }
    } catch (e: IOException) {
        e.printStackTrace()
    }
}
