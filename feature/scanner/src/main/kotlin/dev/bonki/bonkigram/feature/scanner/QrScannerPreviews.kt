package dev.bonki.bonkigram.feature.scanner

import androidx.compose.runtime.Composable
import dev.bonki.bonkigram.core.common.result.DomainError
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreview
import dev.bonki.bonkigram.core.ui.preview.BonkiGramPreviews

@BonkiGramPreviews
@Composable
private fun QrScannerRationalePreview() {
    BonkiGramPreview { QrScannerScreen(QrScannerUiState(ScanPurpose.Any, CameraAccess.Rationale()), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun QrScannerDeniedPreview() {
    BonkiGramPreview { QrScannerScreen(QrScannerUiState(ScanPurpose.Any, CameraAccess.Rationale(true)), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun QrScannerNoCameraPreview() {
    BonkiGramPreview { QrScannerScreen(QrScannerUiState(ScanPurpose.Any, CameraAccess.NoCamera), {}, {}) }
}

@BonkiGramPreviews
@Composable
private fun QrScannerScanningPreview() {
    BonkiGramPreview {
        QrScannerScreen(QrScannerUiState(ScanPurpose.DeviceLogin, CameraAccess.Granted), {}, {}, viewfinder = {})
    }
}

@BonkiGramPreviews
@Composable
private fun QrScannerNotTelegramPreview() {
    BonkiGramPreview {
        QrScannerScreen(
            QrScannerUiState(
                ScanPurpose.Any,
                CameraAccess.Granted,
                result = ScanResult.NotTelegramLink("https://example.com/menu?table=12"),
            ),
            {},
            {},
            viewfinder = {},
        )
    }
}

@BonkiGramPreviews
@Composable
private fun QrScannerFailedPreview() {
    BonkiGramPreview {
        QrScannerScreen(
            QrScannerUiState(ScanPurpose.Any, CameraAccess.Granted, result = ScanResult.Failed(DomainError.Network)),
            {},
            {},
            viewfinder = {},
        )
    }
}
