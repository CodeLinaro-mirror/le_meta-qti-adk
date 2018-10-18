DESCRIPTION = "QTI Voice UI Framework"
LICENSE = "BSD-3-Clause"
LIC_FILES_CHKSUM = "file://${COREBASE}/meta/files/common-licenses/${LICENSE};md5=550794465ba0ec5312d6919e203a55f9"

PR = "r17"
WORKSPACE_VUIFWORKDIR = "adk-voice-ui-framework"

FILESPATH_prepend = "${WORKSPACE}/vendor/qcom/opensource:"

SRC_URI = "\
            file://${WORKSPACE_VUIFWORKDIR} \
            file://voiceUI.service \
            file://sdk_setup/modular/asr-nlu/qualcomm \
            file://sdk_setup/full/avs \
            file://schema/voiceui-schema-db.txt \
          "

require avs-sources.inc

inherit cmake systemd

#By Default AVS is the SDK supported by voice UI Framework
#To add support for other SDKs change your local.conf or add to distro configuration
#e.g. to add cortana add PACKAGECONFIG_append_pn-voice-ui-framework = " cortana"
#unit tests would add required dependency of gtest on to the platform
#TODO: By default,voice-ui-framework is configured with unit tests 

PACKAGECONFIG ??= "avs modular-client unittests"
PACKAGECONFIG_class-native ??= ""

#Syntax : PACKAGECONFIG[f1] = "--with-f1,--without-f1,build-deps-f1,rt-deps-f1"
PACKAGECONFIG[avs] = ",,avs-device-sdk,avs-device-sdk ( >= 1.8)"
PACKAGECONFIG[modular-client] = ",,qualcomm-local-asr,qualcomm-local-asr-staticdev"
PACKAGECONFIG[cortana] = ",,,"
PACKAGECONFIG[googleassistant] = ",,,"
PACKAGECONFIG[baidu] = ",,,"
#Add more package configs to include other dependent SDKs

#Other package configs, e.g. include unittests
PACKAGECONFIG[unittests] = ",,gtest,gtest"


#Add dependencies based on platform
#TBD for Vipertooth
DEPENDS += "${@bb.utils.contains('MACHINE', 'apq8009', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger', '', d)} \
            ${@bb.utils.contains('MACHINE', 'apq8017', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger', '', d)} \
            ${@bb.utils.contains('BASEMACHINE', 'qcs40x', 'curl adk-config adk-ipc jsoncpp gstreamer1.0 gstreamer1.0-plugins-base pa-qti-soundtrigger system-media adk-mediaplayer-lib', '', d)} \
           "

RDEPENDS_${PN} += "${@bb.utils.contains('MACHINE', 'apq8009', 'jsoncpp', '', d)} \
                   ${@bb.utils.contains('MACHINE', 'apq8017', 'jsoncpp', '', d)} \
                   ${@bb.utils.contains('BASEMACHINE', 'qcs40x', 'jsoncpp', '', d)} \
                  "

#Override depends for native builds
DEPENDS_class-native = "gtest"
RDEPENDS_${PN}_class-native = "gtest-native"

#Get AVS specific files
python do_generate_adk_db() {
    import os
    local_work_dir = d.getVar('WORKDIR')+'/schema'
    local_sqlite3 = d.getVar('COMPONENTS_DIR')+'/'+d.getVar('BUILD_ARCH')+'/'+'sqlite3-native/usr/bin/sqlite3'
    #Generate ADK Config database on the source(workspace) 
    cmd_to_gen_database = "cd %s && (%s adk.voiceui.db < voiceui-schema-db.txt || pwd)" % (local_work_dir,local_sqlite3)
    os.system(cmd_to_gen_database)
}

addtask do_generate_adk_db before do_install after do_compile


SRC_DIR = "${WORKSPACE}/vendor/qcom/proprietary/${WORKSPACE_VUIFWORKDIR}/"
S = "${WORKDIR}/${WORKSPACE_VUIFWORKDIR}/"


# Specify any options you want to pass to cmake using EXTRA_OECMAKE:
# TODO: Separate UnitTests as per definition of BUILD_MODULAR_CLIENT and BUILD_AVS
EXTRA_OECMAKE = " \
                  ${@bb.utils.contains('PACKAGECONFIG', 'avs modular-client unittests', '-DBUILD_TARGET_UNIT_TESTS=1', '', d)} \
                  ${@bb.utils.contains('PACKAGECONFIG', 'avs', '-DBUILD_AVS=1', '', d)} \
                  ${@bb.utils.contains('PACKAGECONFIG', 'modular-client', '-DBUILD_MODULAR_CLIENT=1', '', d)} \
                  -DSYSROOT_DIR="${STAGING_DIR_TARGET}" \
                  -DCONFIG_VOICEUI_DB_PATH=${userfsdatadir}/adk.voiceui.db \
                "
#AVS CONFIG - START 
EXTRA_OECMAKE += "-DGSTREAMER_MEDIA_PLAYER=ON \
 -DSYSROOT_DIR=${PKG_CONFIG_SYSROOT_DIR}"
#AVS CONFIG - END 

#Native build by default has unit tests
EXTRA_OECMAKE_class-native = "-DBUILD_TARGET_UNIT_TESTS=1 -DBUILD_HOST_SANITY_TESTS=1"

#Allow packaging unversioned libraries 
#TODO: Version
SOLIBS = ".so"
FILES_SOLIBSDEV = ""

#Specify install appends for target builds
do_install_append_class-target() {

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/voiceUI.service -D ${D}${systemd_system_unitdir}

    install -d ${D}${userfsdatadir}/voice-ui-framework
    install -d ${D}${datadir}/sounds/vipertooth

    #modular-client Setup Files
    if ${@bb.utils.contains('PACKAGECONFIG', 'modular-client', 'true', 'false', d)}; then
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/HeySnapdragon.uim ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/model.english.1.0_1.1.2.fixed.svd.asr ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/sdk_setup/full/avs/voice_prompts/Alexa_*.mp3 ${D}${datadir}/sounds/vipertooth
        install -m 0644 ${WORKDIR}/sdk_setup/modular/asr-nlu/qualcomm/canned_mp3_files/*.mp3 ${D}${userfsdatadir}/voice-ui-framework
    fi
    #AVS Setup Files
    if ${@bb.utils.contains('PACKAGECONFIG', 'avs', 'true', 'false', d)}; then
        install -m 0644 ${WORKDIR}/sdk_setup/full/avs/sm3_gmm_0703_cnn_jan08_Alexa.uim ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/med_system_alerts_melodic_01._TTH_.mp3 ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/med_system_alerts_melodic_02._TTH_.mp3 ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/med_system_alerts_melodic_01_short._TTH_.wav ${D}${userfsdatadir}/voice-ui-framework
        install -m 0644 ${WORKDIR}/med_system_alerts_melodic_02_short._TTH_.wav ${D}${userfsdatadir}/voice-ui-framework
    fi

    #Install unit tests if package config enables unit tests, override default installations
    if ${@bb.utils.contains('PACKAGECONFIG', 'unittests', 'true', 'false', d)}; then
        install -d ${D}${userfsdatadir}/voice-ui-framework/unit-tests
        mv ${D}/${bindir}/*Test* ${D}${userfsdatadir}/voice-ui-framework/unit-tests
    fi

    # Install the database file in the same directory as other db files
    # TODO: Why?
    install -m 0644 ${WORKDIR}/schema/adk.voiceui.db ${D}${userfsdatadir}

}
FILES_${PN}-dbg += "${@bb.utils.contains('PACKAGECONFIG', 'unittests', '${userfsdatadir}/voice-ui-framework/unit-tests/.debug', '', d)}"

FILES_${PN} += " \
    ${systemd_system_unitdir} \
    ${userfsdatadir} \
    ${datadir} \
    "

SYSTEMD_SERVICE_${PN} = "voiceUI.service"

BBCLASSEXTEND = "native"
