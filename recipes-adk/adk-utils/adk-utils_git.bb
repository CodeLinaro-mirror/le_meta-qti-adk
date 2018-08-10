SUMMARY = "ADK utilities"
SECTION = "examples"
LICENSE = "BSD-3-Clause"
DEPENDS = ""

FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource/:"
SRC_URI = "file://adk-utils/"
S = "${WORKDIR}/adk-utils"

ALLOW_EMPTY_${PN} = "1"

inherit cmake pkgconfig
