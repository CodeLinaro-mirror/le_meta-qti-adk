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

RDEPENDS_packagegroup-adk-system = " \
    lib32-pulseaudio-server \
    lib32-gstreamer1.0-plugins-base \
    lib32-gstreamer1.0-plugins-good \
    lib32-gstreamer1.0-plugins-bad \
    lib32-gstreamer1.0-libav \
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

