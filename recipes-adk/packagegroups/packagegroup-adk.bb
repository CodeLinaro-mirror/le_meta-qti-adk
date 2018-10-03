SUMMARY = "ADK package groups"

PR="r1"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PACKAGES = " \
    packagegroup-adk \
    packagegroup-adk-system \
    packagegroup-adk-tests \
    packagegroup-adk-utils \
    "

# For multilib systems, we pick up 32- and 64-bit versions of these packages
RDEPENDS_packagegroup-adk-system = " \
    gstreamer1.0-plugins-base \
    gstreamer1.0-plugins-good \
    gstreamer1.0-plugins-bad \
    gstreamer1.0-libav \
    "

RDEPENDS_packagegroup-adk = " \
    packagegroup-adk-system \
    adk-managers \
    voice-ui-framework \
    "

RDEPENDS_packagegroup-adk-tests = " \
    adk-mediaplayer-lib-tests \
    "

RDEPENDS_packagegroup-adk-utils = " \
    adk-mediaplayer-lib-cli \
    pulseaudio-misc \
    "

