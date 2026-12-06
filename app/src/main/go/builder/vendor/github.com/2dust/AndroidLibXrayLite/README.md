# AndroidLibXrayLite

## Build requirements
* JDK
* Android SDK
* Android NDK
* Go
* gomobile

Install the latest stable Android SDK Platform and NDK through the SDK Manager.
Set `ANDROID_HOME` to your Android SDK directory. Install the latest Gomobile
with `go install golang.org/x/mobile/cmd/gomobile@latest` and put Go's binary
directory on `PATH`.

## Build instructions
1. `git clone [repo] && cd AndroidLibXrayLite`
2. `gomobile init`
3. `go mod tidy -v`
4. `gomobile bind -v -androidapi 24 -trimpath -ldflags='-s -w -buildid= -checklinkname=0' ./`
