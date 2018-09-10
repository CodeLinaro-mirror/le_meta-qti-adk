#This file specifies the upstream AVS Sources required by the SDK
SRC_URI += "\
            https://images-na.ssl-images-amazon.com/images/G/01/mobile-apps/dex/alexa/alexa-voice-service/docs/audio/states/med_system_alerts_melodic_02._TTH_.mp3;name=melodic02\
            https://images-na.ssl-images-amazon.com/images/G/01/mobile-apps/dex/alexa/alexa-voice-service/docs/audio/states/med_system_alerts_melodic_01._TTH_.mp3;name=melodic01\
            https://images-na.ssl-images-amazon.com/images/G/01/mobile-apps/dex/alexa/alexa-voice-service/docs/audio/states/med_system_alerts_melodic_02_short._TTH_.wav;name=melodic02_short\
            https://images-na.ssl-images-amazon.com/images/G/01/mobile-apps/dex/alexa/alexa-voice-service/docs/audio/states/med_system_alerts_melodic_01_short._TTH_.wav;name=melodic01_short\
          "
SRC_URI[melodic02.md5sum] = "0c943e4d49907bb345277656c37e55db"
SRC_URI[melodic02.sha256sum] = "b7f081bd3188541100ee3f4df3075a218207f852f670d0e1eed90659fcf3212e"

SRC_URI[melodic01.md5sum] = "0e2f42b7cb35c160a2783a8104d1cb2d"
SRC_URI[melodic01.sha256sum] = "fb0a0c54fb9ec8a81d2bf26ddacb222eed8d815f43e89751f2c38474db562b6e"

SRC_URI[melodic02_short.md5sum] = "4638324a21d6264f0dc2c6d586371da8"
SRC_URI[melodic02_short.sha256sum] = "917e54d9ebdf800cf699d198e7e5264dd29935c38ee4303b1466f8b0ea56b97b"

SRC_URI[melodic01_short.md5sum] = "fa0a26a6ec836974d853631e26036ed3"
SRC_URI[melodic01_short.sha256sum] = "7127b48854fbc2fe94a89b3746b31f649042dcac592073840db18f7cc95c7147"
