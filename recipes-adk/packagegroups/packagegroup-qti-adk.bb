DESCRIPTION = "software suite for Audio Kit Developers"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qti-adk \
'

RDEPENDS_${PN} = " \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', 'packagegroup-adk bt-manager', '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', 'packagegroup-adk-pulseaudio', '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', bb.utils.contains('DISTRO', 'debug', 'packagegroup-adk-tests packagegroup-adk-utils', '', d), '', d)} \
                "
