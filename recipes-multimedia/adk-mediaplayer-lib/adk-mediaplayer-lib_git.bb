DESCRIPTION = "MediaPlayer Library"
DEPENDS = "gstreamer1.0 \
           gstreamer1.0-plugins-base \
           glib-2.0 \
           systemd \
           adk-config \
           configdb"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH = "${WORKSPACE}/vendor/qcom/opensource:"

SRC_URI = "file://${BPN} \
        git://source.codeaurora.org/quic/lc/external/github.com/google/googletest;nobranch=1;tag=release-1.8.0;destsuffix=${BPN}/gtest"

S = "${WORKDIR}/${BPN}"
EXTRA_OECMAKE = " \
                 -DGTEST_DIR="${S}/gtest" \
                 -DDATA_DIR="/usr/share/${BPN}/media" \
                 -DCONFIG_MEDIAPLAYER_DB="/data/adk.mediaplayer.db" \
                "

inherit cmake pkgconfig

FILES_${PN} = "\
        ${libdir}/libadk-mediaplayer.so"

FILES_${PN}-tests = "\
        ${bindir}/mediaplayer-test"

FILES_${PN}-dev = "\
        ${includedir}/adk/mediaplayer.h \
        ${libdir}/pkgconfig/adk-mediaplayer.pc"

FILES_${PN}-dbg = "\
        ${bindir}/.debug/mediaplayer-cli \
        ${bindir}/.debug/mediaplayer-test \
        ${libdir}/.debug/libadk-mediaplayer.so"

FILES_${PN}-data = "\
        /usr/share/${BPN}/media/audio.ogg \
        /usr/share/${BPN}/media/audio.m4a \
        /usr/share/${BPN}/media/image.png"

FILES_${PN}-cli = "\
        ${bindir}/mediaplayer-cli"

RDEPENDS_${PN} = "gstreamer1.0-plugins-base-playback \
                  gstreamer1.0-plugins-base-app \
                  libsystemd"
RDEPENDS_${PN}-tests = "${PN}-data"

PACKAGES = "${PN} ${PN}-dbg ${PN}-dev ${PN}-tests ${PN}-data ${PN}-cli"
