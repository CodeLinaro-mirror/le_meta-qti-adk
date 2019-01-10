DESCRIPTION = "QTI Voice UI Framework"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

PR = "r20"
WORKSPACE_VUIFWORKDIR = "adk-voice-ui-framework"

FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource:"

SRC_URI = "\
            file://${WORKSPACE_VUIFWORKDIR} \
            file://voiceUI.service \
            file://sdk_setup \
            file://schema/voiceui-schema-db.txt \
          "

require avs-sources.inc

inherit cmake systemd

#By Default AVS is the SDK supported by voice UI Framework
#To add support for other SDKs change your local.conf or add to distro configuration
#e.g. to add cortana add PACKAGECONFIG_append_pn-voice-ui-framework = " cortana"
# Build system picks the package based on the machine arch
# By Default AVS is enabled on all platforms

PACKAGECONFIG ??= "avs \
                  ${@bb.utils.contains('MACHINE_ARCH', 'qcs405_som1', 'avs modular-client', '', d)} \
                  "

#Syntax : PACKAGECONFIG[f1] = "--with-f1,--without-f1,build-deps-f1,rt-deps-f1"
PACKAGECONFIG[avs] = ",,avs-device-sdk,avs-device-sdk ( >= 1.10)"
PACKAGECONFIG[modular-client] = ",,qti-local-asr,qti-local-asr-staticdev"
PACKAGECONFIG[cortana] = ",,,"
PACKAGECONFIG[googleassistant] = ",,,"
PACKAGECONFIG[baidu] = ",,,"
#Add more package configs to include other dependent SDKs


#Add dependencies based on platform
#TBD for Vipertooth
DEPENDS += "${@bb.utils.contains('MACHINE', 'apq8009', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger', '', d)} \
            ${@bb.utils.contains('MACHINE', 'apq8017', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger', '', d)} \
            ${@bb.utils.contains('BASEMACHINE', 'qcs40x', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger system-media adk-mediaplayer-lib adk-messages adk-message-service', '', d)} \
            ${@bb.utils.contains('PACKAGECONFIG', 'avs modular-client', 'gtest', '', d)} \
           "

RDEPENDS_${PN} += "${@bb.utils.contains('MACHINE', 'apq8009', 'jsoncpp', '', d)} \
                   ${@bb.utils.contains('MACHINE', 'apq8017', 'jsoncpp', '', d)} \
                   ${@bb.utils.contains('BASEMACHINE', 'qcs40x', 'jsoncpp', '', d)} \
                   ${@bb.utils.contains('PACKAGECONFIG', 'avs modular-client', 'gtest', '', d)} \
                  "
#RDEPENDS_${PN}-tests = "${PN}"

SRC_DIR = "${WORKSPACE}/vendor/qcom/proprietary/${WORKSPACE_VUIFWORKDIR}/"
S = "${WORKDIR}/${WORKSPACE_VUIFWORKDIR}/"


# Specify any options you want to pass to cmake using EXTRA_OECMAKE:
# TODO: Separate UnitTests as per definition of BUILD_MODULAR_CLIENT and BUILD_AVS
EXTRA_OECMAKE = " \
                  ${@bb.utils.contains('PACKAGECONFIG', 'avs modular-client', '', '', d)} \
                  ${@bb.utils.contains('PACKAGECONFIG', 'avs', '-DBUILD_AVS=1', '', d)} \
                  ${@bb.utils.contains('PACKAGECONFIG', 'modular-client', '-DBUILD_MODULAR_CLIENT=1', '', d)} \
                  -DSYSROOT_DIR="${STAGING_DIR_TARGET}" \
                  -DCONFIG_VOICEUI_DB_PATH=${userfsdatadir}/adk.voiceui.db \
                "


EXTRA_OECMAKE += "-DGSTREAMER_MEDIA_PLAYER=ON \
 -DSYSROOT_DIR=${PKG_CONFIG_SYSROOT_DIR}"


#Allow packaging unversioned libraries 
#TODO: Version
SOLIBS = ".so"
FILES_SOLIBSDEV = ""

#Specify install appends
do_install_append() {

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/voiceUI.service -D ${D}${systemd_system_unitdir}

    install -d ${D}${userfsdatadir}/voice-ui-framework
    install -d ${D}${datadir}/sounds/vipertooth

    #modular-client Setup Files
    if ${@bb.utils.contains('PACKAGECONFIG', 'modular-client', 'true', 'false', d)}; then
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/HeySnapdragon.uim ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/model.fixed.1.0_1.2.0.asr ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/canned_mp3_files/*.mp3 ${D}${userfsdatadir}/voice-ui-framework
    fi
    #AVS Setup Files
    if ${@bb.utils.contains('PACKAGECONFIG', 'avs', 'true', 'false', d)}; then
        install -m 0644 ${WORKDIR}/sdk_setup/full/avs/sm3_gmm_0703_cnn_jan08_Alexa.uim ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/med_system_alerts_* ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/sdk_setup/full/avs/voice_prompts/Alexa_*.mp3 ${D}${datadir}/sounds/vipertooth
    fi
}

#FILES_${PN}-tests = "\
#    ${bindir}/*Test* \
#    "

FILES_${PN} += " \
    ${systemd_system_unitdir} \
    ${userfsdatadir} \
    ${datadir} \
    "

SYSTEMD_SERVICE_${PN} = "voiceUI.service"

#PACKAGES =+ "${PN}-tests"
