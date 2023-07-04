# select the Wayland option for the RDK backend
PACKAGECONFIG:pn-wpebackend-rdk = "wayland"

SRC_URI:remove = "git://github.com/WebPlatformForEmbedded/WPEBackend-rdk.git;protocol=https;branch=master"
SRC_URI += "${CLO_LE_GIT}/WebPlatformForEmbedded/WPEBackend-rdk.git;protocol=https;branch=caf_migration/webback/master"

