SUMMARY = "QSAP modules on-target test project"
SECTION = "examples"
LICENSE = "BSD-3-Clause"
DEPENDS = "gtest adk-ipc"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
FILESPATH_prepend = "${WORKSPACE}/:"

SRC_URI = "file://qsap/modules/target-test/"

SRC_DIR = "${WORKSPACE}/qsap/modules/target-test"
S = "${WORKDIR}/qsap/modules/target-test"

RDEPENDS_${PN} = "gtest"

INSANE_SKIP_${PN} += "dev-deps"

inherit cmake pkgconfig
