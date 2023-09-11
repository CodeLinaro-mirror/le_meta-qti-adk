SUMMARY = "ADK package groups"

PR="r1"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PACKAGES = " \
    packagegroup-adk \
    packagegroup-adk-tests \
    packagegroup-adk-utils \
    "

RDEPENDS:packagegroup-adk = " \
    adk-managers \
    livesource-service \
    "
#Note : below are commented out and can be added only if needed
#voice-ui-framework
#iotsys
#adk-system-interface-sampleapp
#${@bb.utils.contains('MULTILIB_VARIANTS', 'lib32', 'lib32-bt-manager', 'bt-manager', d)}

RDEPENDS:packagegroup-adk-tests = " \
    adk-mediaplayer-lib-tests \
    "

RDEPENDS:packagegroup-adk-utils = " \
    adk-mediaplayer-lib-cli \
    pulseaudio-misc \
    adk-message-service-utils \
    "

