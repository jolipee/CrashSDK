import kotlinx.serialization.Serializable

@Serializable
data class CrashReport(
    val eventType: String,
    val failure: FailureData,
    val device: DeviceData
)

@Serializable
data class FailureData(val exceptionType: String, val message: String, val stackTrace: String)

@Serializable
data class DeviceData(val model: String, val manufacturer: String, val batteryLevel: Int)