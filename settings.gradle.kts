rootProject.name = "ItemCAT"

val ramDiskRoot = providers.gradleProperty("itemcat.ramDiskRoot")
    .orNull
    ?.let { File(it) }

buildCache {
    local {
        ramDiskRoot?.let {
            directory = it.resolve("cache")
        }
    }
}