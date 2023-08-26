DESCRIPTION = "software suite for Audio Kit Developers"

inherit packagegroup

PROVIDES = "${PACKAGES}"

PACKAGES = ' \
    packagegroup-qti-adk \
'

RDEPENDS:${PN} = " \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', 'packagegroup-adk', '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', 'packagegroup-adk-pulseaudio', '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', 'packagegroup-adk-gstreamer', '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', bb.utils.contains('MULTILIB_VARIANTS', 'lib32', 'lib32-packagegroup-adk-gstreamer', '', d), '', d)} \
                ${@bb.utils.contains('DISTRO_FEATURES', 'qti-adk', bb.utils.contains('DISTRO', 'debug', 'packagegroup-adk-tests packagegroup-adk-utils', '', d), '', d)} \
                "
