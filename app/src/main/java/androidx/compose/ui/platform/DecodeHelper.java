package androidx.compose.ui.platform;

/* JADX INFO: compiled from: AndroidClipboardManager.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0015\u0010\t\u001a\u00020\nH\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0002J\u0013\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0013\u0010\u0015\u001a\u00020\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001aø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u0018J\u0006\u0010\u001c\u001a\u00020\u001dJ\b\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020\"J\n\u0010#\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020'H\u0002J\u0013\u0010(\u001a\u00020)ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b*\u0010\u0012J\u0015\u0010+\u001a\u00020,H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b-\u0010\u0012R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"Landroidx/compose/ui/platform/DecodeHelper;", "", androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_STRING, "", "(Ljava/lang/String;)V", "parcel", "Landroid/os/Parcel;", "dataAvailable", "", "decodeBaselineShift", "Landroidx/compose/ui/text/style/BaselineShift;", "decodeBaselineShift-y9eOQZs", "()F", "decodeByte", "", "decodeColor", "Landroidx/compose/ui/graphics/Color;", "decodeColor-0d7_KjU", "()J", "decodeFloat", "", "decodeFontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "decodeFontStyle-_-LCdwA", "()I", "decodeFontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "decodeFontSynthesis-GVVA2EU", "decodeFontWeight", "Landroidx/compose/ui/text/font/FontWeight;", "decodeInt", "decodeShadow", "Landroidx/compose/ui/graphics/Shadow;", "decodeSpanStyle", "Landroidx/compose/ui/text/SpanStyle;", "decodeString", "decodeTextDecoration", "Landroidx/compose/ui/text/style/TextDecoration;", "decodeTextGeometricTransform", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "decodeTextUnit", "Landroidx/compose/ui/unit/TextUnit;", "decodeTextUnit-XSAIIZE", "decodeULong", "Lkotlin/ULong;", "decodeULong-s-VKNKU", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DecodeHelper {
    public static final int $stable = 8;
    private final android.os.Parcel parcel;

    public DecodeHelper(java.lang.String str) {
        android.os.Parcel parcelObtain = android.os.Parcel.obtain();
        this.parcel = parcelObtain;
        byte[] bArrDecode = android.util.Base64.decode(str, 0);
        parcelObtain.unmarshall(bArrDecode, 0, bArrDecode.length);
        parcelObtain.setDataPosition(0);
    }

    public final androidx.compose.ui.text.SpanStyle decodeSpanStyle() {
        androidx.compose.ui.platform.MutableSpanStyle mutableSpanStyle;
        androidx.compose.ui.platform.MutableSpanStyle mutableSpanStyle2 = mutableSpanStyle;
        androidx.compose.ui.platform.MutableSpanStyle mutableSpanStyle3 = new androidx.compose.ui.platform.MutableSpanStyle(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 16383, null);
        while (this.parcel.dataAvail() > 1) {
            byte bDecodeByte = decodeByte();
            if (bDecodeByte != 1) {
                mutableSpanStyle = mutableSpanStyle2;
                if (bDecodeByte == 2) {
                    if (dataAvailable() >= 5) {
                        mutableSpanStyle.m5084setFontSizeR2X_6o(m5056decodeTextUnitXSAIIZE());
                        mutableSpanStyle2 = mutableSpanStyle;
                    } else {
                        return mutableSpanStyle.toSpanStyle();
                    }
                } else if (bDecodeByte == 3) {
                    if (dataAvailable() >= 4) {
                        mutableSpanStyle.setFontWeight(decodeFontWeight());
                        mutableSpanStyle2 = mutableSpanStyle;
                    } else {
                        return mutableSpanStyle.toSpanStyle();
                    }
                } else if (bDecodeByte == 4) {
                    if (dataAvailable() >= 1) {
                        mutableSpanStyle.m5085setFontStylemLjRB2g(androidx.compose.ui.text.font.FontStyle.m5402boximpl(m5054decodeFontStyle_LCdwA()));
                        mutableSpanStyle2 = mutableSpanStyle;
                    } else {
                        return mutableSpanStyle.toSpanStyle();
                    }
                } else if (bDecodeByte != 5) {
                    if (bDecodeByte == 6) {
                        mutableSpanStyle.setFontFeatureSettings(decodeString());
                    } else if (bDecodeByte == 7) {
                        if (dataAvailable() >= 5) {
                            mutableSpanStyle.m5087setLetterSpacingR2X_6o(m5056decodeTextUnitXSAIIZE());
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    } else if (bDecodeByte == 8) {
                        if (dataAvailable() >= 4) {
                            mutableSpanStyle.m5082setBaselineShift_isdbwI(androidx.compose.ui.text.style.BaselineShift.m5571boximpl(m5051decodeBaselineShifty9eOQZs()));
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    } else if (bDecodeByte == 9) {
                        if (dataAvailable() >= 8) {
                            mutableSpanStyle.setTextGeometricTransform(decodeTextGeometricTransform());
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    } else if (bDecodeByte == 10) {
                        if (dataAvailable() >= 8) {
                            mutableSpanStyle.m5081setBackground8_81llA(m5053decodeColor0d7_KjU());
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    } else if (bDecodeByte == 11) {
                        if (dataAvailable() >= 4) {
                            mutableSpanStyle.setTextDecoration(decodeTextDecoration());
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    } else if (bDecodeByte == 12) {
                        if (dataAvailable() >= 20) {
                            mutableSpanStyle.setShadow(decodeShadow());
                        } else {
                            return mutableSpanStyle.toSpanStyle();
                        }
                    }
                    mutableSpanStyle2 = mutableSpanStyle;
                } else if (dataAvailable() >= 1) {
                    mutableSpanStyle.m5086setFontSynthesistDdu0R4(androidx.compose.ui.text.font.FontSynthesis.m5413boximpl(m5055decodeFontSynthesisGVVA2EU()));
                    mutableSpanStyle2 = mutableSpanStyle;
                } else {
                    return mutableSpanStyle.toSpanStyle();
                }
            } else {
                if (dataAvailable() < 8) {
                    break;
                }
                mutableSpanStyle2.m5083setColor8_81llA(m5053decodeColor0d7_KjU());
            }
        }
        mutableSpanStyle = mutableSpanStyle2;
        return mutableSpanStyle.toSpanStyle();
    }

    /* JADX INFO: renamed from: decodeColor-0d7_KjU, reason: not valid java name */
    public final long m5053decodeColor0d7_KjU() {
        return androidx.compose.ui.graphics.Color.m3470constructorimpl(m5052decodeULongsVKNKU());
    }

    /* JADX INFO: renamed from: decodeTextUnit-XSAIIZE, reason: not valid java name */
    public final long m5056decodeTextUnitXSAIIZE() {
        long jM6020getUnspecifiedUIouoOA;
        byte bDecodeByte = decodeByte();
        if (bDecodeByte == 1) {
            jM6020getUnspecifiedUIouoOA = androidx.compose.ui.unit.TextUnitType.INSTANCE.m6019getSpUIouoOA();
        } else if (bDecodeByte == 2) {
            jM6020getUnspecifiedUIouoOA = androidx.compose.ui.unit.TextUnitType.INSTANCE.m6018getEmUIouoOA();
        } else {
            jM6020getUnspecifiedUIouoOA = androidx.compose.ui.unit.TextUnitType.INSTANCE.m6020getUnspecifiedUIouoOA();
        }
        if (androidx.compose.ui.unit.TextUnitType.m6014equalsimpl0(jM6020getUnspecifiedUIouoOA, androidx.compose.ui.unit.TextUnitType.INSTANCE.m6020getUnspecifiedUIouoOA())) {
            return androidx.compose.ui.unit.TextUnit.INSTANCE.m5997getUnspecifiedXSAIIZE();
        }
        return androidx.compose.ui.unit.TextUnitKt.m5998TextUnitanM5pPY(decodeFloat(), jM6020getUnspecifiedUIouoOA);
    }

    public final androidx.compose.ui.text.font.FontWeight decodeFontWeight() {
        return new androidx.compose.ui.text.font.FontWeight(decodeInt());
    }

    /* JADX INFO: renamed from: decodeFontStyle-_-LCdwA, reason: not valid java name */
    public final int m5054decodeFontStyle_LCdwA() {
        byte bDecodeByte = decodeByte();
        if (bDecodeByte == 0) {
            return androidx.compose.ui.text.font.FontStyle.INSTANCE.m5412getNormal_LCdwA();
        }
        if (bDecodeByte == 1) {
            return androidx.compose.ui.text.font.FontStyle.INSTANCE.m5411getItalic_LCdwA();
        }
        return androidx.compose.ui.text.font.FontStyle.INSTANCE.m5412getNormal_LCdwA();
    }

    /* JADX INFO: renamed from: decodeFontSynthesis-GVVA2EU, reason: not valid java name */
    public final int m5055decodeFontSynthesisGVVA2EU() {
        byte bDecodeByte = decodeByte();
        if (bDecodeByte == 0) {
            return androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5423getNoneGVVA2EU();
        }
        if (bDecodeByte == 1) {
            return androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5422getAllGVVA2EU();
        }
        if (bDecodeByte == 3) {
            return androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5424getStyleGVVA2EU();
        }
        if (bDecodeByte == 2) {
            return androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5425getWeightGVVA2EU();
        }
        return androidx.compose.ui.text.font.FontSynthesis.INSTANCE.m5423getNoneGVVA2EU();
    }

    /* JADX INFO: renamed from: decodeBaselineShift-y9eOQZs, reason: not valid java name */
    private final float m5051decodeBaselineShifty9eOQZs() {
        return androidx.compose.ui.text.style.BaselineShift.m5572constructorimpl(decodeFloat());
    }

    private final androidx.compose.ui.text.style.TextGeometricTransform decodeTextGeometricTransform() {
        return new androidx.compose.ui.text.style.TextGeometricTransform(decodeFloat(), decodeFloat());
    }

    private final androidx.compose.ui.text.style.TextDecoration decodeTextDecoration() {
        int iDecodeInt = decodeInt();
        boolean z = (androidx.compose.ui.text.style.TextDecoration.INSTANCE.getLineThrough().getMask() & iDecodeInt) != 0;
        boolean z2 = (iDecodeInt & androidx.compose.ui.text.style.TextDecoration.INSTANCE.getUnderline().getMask()) != 0;
        if (z && z2) {
            return androidx.compose.ui.text.style.TextDecoration.INSTANCE.combine(kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new androidx.compose.ui.text.style.TextDecoration[]{androidx.compose.ui.text.style.TextDecoration.INSTANCE.getLineThrough(), androidx.compose.ui.text.style.TextDecoration.INSTANCE.getUnderline()}));
        }
        if (z) {
            return androidx.compose.ui.text.style.TextDecoration.INSTANCE.getLineThrough();
        }
        if (z2) {
            return androidx.compose.ui.text.style.TextDecoration.INSTANCE.getUnderline();
        }
        return androidx.compose.ui.text.style.TextDecoration.INSTANCE.getNone();
    }

    private final androidx.compose.ui.graphics.Shadow decodeShadow() {
        return new androidx.compose.ui.graphics.Shadow(m5053decodeColor0d7_KjU(), androidx.compose.ui.geometry.OffsetKt.Offset(decodeFloat(), decodeFloat()), decodeFloat(), null);
    }

    private final byte decodeByte() {
        return this.parcel.readByte();
    }

    private final int decodeInt() {
        return this.parcel.readInt();
    }

    /* JADX INFO: renamed from: decodeULong-s-VKNKU, reason: not valid java name */
    private final long m5052decodeULongsVKNKU() {
        return kotlin.ULong.m6549constructorimpl(this.parcel.readLong());
    }

    private final float decodeFloat() {
        return this.parcel.readFloat();
    }

    private final java.lang.String decodeString() {
        return this.parcel.readString();
    }

    private final int dataAvailable() {
        return this.parcel.dataAvail();
    }
}
