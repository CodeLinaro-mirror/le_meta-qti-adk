SUMMARY = "ADK utilities"
SECTION = "libs"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"
DEPENDS = ""

FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource/:"
SRC_URI = "file://adk-utils/"
S = "${WORKDIR}/adk-utils"

ALLOW_EMPTY_${PN} = "1"
EXTRA_OECMAKE ="-DADK_LOG_BACKEND_DEFAULT_STDERR=OFF -DADK_LOG_BACKEND_DEFAULT_SYSLOG=ON -DADK_LOG_LEVEL=ERROR"

inherit cmake pkgconfig
