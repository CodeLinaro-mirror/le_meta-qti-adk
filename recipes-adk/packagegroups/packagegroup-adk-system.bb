SUMMARY = "ADK package groups (system)"

PR="r1"

PACKAGE_ARCH = "${MACHINE_ARCH}"

inherit packagegroup

PACKAGES = " \
    packagegroup-adk-system \
    "

# For multilib systems, we pick up 32- and 64-bit versions of these packages
RDEPENDS_packagegroup-adk-system = " \
    gstreamer1.0-plugins-base \
    gstreamer1.0-plugins-good \
    gstreamer1.0-plugins-bad \
    gstreamer1.0-libav \
    "
