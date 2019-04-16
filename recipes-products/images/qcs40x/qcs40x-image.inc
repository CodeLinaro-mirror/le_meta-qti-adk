IMAGE_INSTALL += "packagegroup-adk"
IMAGE_INSTALL += "ca-certificates"

# Install tests and utils on non-production builds
IMAGE_INSTALL += "${@bb.utils.contains('VARIANT', 'user debug', '', 'pa-qti-soundtrigger', d)}"

# PulseAudio server is 32-bit only as qahw is 32-bit only
IMAGE_INSTALL += "${@bb.utils.contains('MULTILIB_VARIANTS', 'lib32', 'lib32-packagegroup-adk-pulseaudio', 'packagegroup-adk-pulseaudio', d)}"


IMAGE_INSTALL += "${@bb.utils.contains('MULTILIB_VARIANTS', 'lib32', 'lib32-pulseaudio-effects', 'pulseaudio-effects', d)}"
