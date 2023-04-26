
SRC_URI_remove = "${CLO_LA_GIT}/platform/system/core;protocol=https;nobranch=1;rev=fb09a4583339baba8eff9ec52f30710572c9632c;subpath=libcrypto_utils"
SRC_URI = "${CLO_LA_GIT}/platform/system/core;protocol=https;nobranch=1;rev=fb09a4583339baba8eff9ec52f30710572c9632c;subpath=libcrypto_utils"
SRC_URI += "file://Add-autotool-make-files-for-libcrypto_utils.patch"

