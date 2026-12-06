package libv2ray

import (
	"errors"
	"io"
	"os"
	"path/filepath"
	"sync/atomic"

	corefilesystem "github.com/xtls/xray-core/common/platform/filesystem"
	mobasset "golang.org/x/mobile/asset"
)

var mobileAssetsEnabled atomic.Bool

func init() {
	// Xray reads this hook without synchronization. Install it before use.
	readFile := corefilesystem.NewFileReader
	corefilesystem.NewFileReader = func(path string) (io.ReadCloser, error) {
		reader, err := readFile(path)
		if mobileAssetsEnabled.Load() && errors.Is(err, os.ErrNotExist) {
			_, file := filepath.Split(path)
			return mobasset.Open(file)
		}
		return reader, err
	}
}
