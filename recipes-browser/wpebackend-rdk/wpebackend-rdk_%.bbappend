# select the Wayland option for the RDK backend
PACKAGECONFIG_pn-wpebackend-rdk = "wayland"

SRC_URI_remove = "git://github.com/WebPlatformForEmbedded/WPEBackend-rdk.git;protocol=https;branch=master"
SRC_URI += "git://git.codelinaro.org/clo/le/WebPlatformForEmbedded/WPEBackend-rdk.git;protocol=https;branch=caf_migration/webback/master"

