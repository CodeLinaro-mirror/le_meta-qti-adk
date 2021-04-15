DESCRIPTION = "MediaPlayer Library"
DEPENDS = "gstreamer1.0 \
           gstreamer1.0-plugins-base \
           glib-2.0 \
           libsystemdq \
           adk-config \
           configdb \
           gtest \
           adk-utils"

LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

FILESPATH = "${WORKSPACE}/vendor/qcom/opensource:"

SRC_URI = "file://${BPN}"

S = "${WORKDIR}/${BPN}"

PACKAGECONFIG[dualmono] = "-DWITH_DUALMONO_ENABLED=ON, -DWITH_DUALMONO_ENABLED=OFF,,"
PACKAGECONFIG[ppconfig] = "-DWITH_PP_CONFIG_ENABLED=ON, -DWITH_PP_CONFIG_ENABLED=OFF,,"
PACKAGECONFIG[dolbymelodpp] = "-DWITH_MELOD_DOLBY_PP_PLUGINS=ON, -DWITH_MELOD_DOLBY_PP_PLUGINS=OFF, audio-qap-wrapper audio-melod-gst-noship, audio-melod-noship audio-melod-gst-noship"
PACKAGECONFIG_qcs40x += "dualmono ppconfig dolbymelodpp "

EXTRA_OECMAKE = " \
                 -DDATA_DIR="/usr/share/${BPN}/media" \
                 -DCONFIG_MEDIAPLAYER_DB="/data/adk.mediaplayer.db" \
                 ${@bb.utils.contains_any('BASEMACHINE', 'qcs40x sdmsteppe qrb5165', '-DBASEMACHINE=qcs40x', '', d)} \
                "
EXTRA_OECMAKE_append_nf-32 = " -DTARGET_NF=1 "
inherit cmake pkgconfig

SOLIBS = ".so"
FILES_SOLIBSDEV = ""

FILES_${PN}-tests = "\
        ${bindir}/mediaplayer-test"

FILES_${PN}-data = "\
        /usr/share/${BPN}/media/audio.ogg \
        /usr/share/${BPN}/media/audio.m4a \
        /usr/share/${BPN}/media/image.png"

FILES_${PN}-cli = "\
        ${bindir}/mediaplayer-cli"

RDEPENDS_${PN} = "gstreamer1.0-plugins-base-playback \
                  gstreamer1.0-plugins-base-app \
                  libsystemdq \
                 "
RDEPENDS_${PN}-tests = "${PN}-data"

PACKAGES =+ "${PN}-tests ${PN}-data ${PN}-cli"

PACKAGE_ARCH = "${MACHINE_ARCH}"
