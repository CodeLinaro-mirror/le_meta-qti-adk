FILESEXTRAPATHS_prepend := "${THISDIR}:"
SRC_URI += "file://00-jsoncpp_lib64_suffix.patch"
BBCLASSEXTEND = "native"