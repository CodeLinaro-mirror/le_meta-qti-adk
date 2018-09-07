IMAGE_INSTALL += "packagegroup-adk"
IMAGE_INSTALL += "ca-certificates"
IMAGE_INSTALL_remove = "lib32-alexa-voice-client alexa-voice-client"

# Install tests and utils on non-production builds
IMAGE_INSTALL += "${@base_contains('VARIANT', 'user debug', '', 'packagegroup-adk-tests packagegroup-adk-utils', d)}"
