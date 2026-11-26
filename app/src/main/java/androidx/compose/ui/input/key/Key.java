package androidx.compose.ui.input.key;

/* JADX INFO: compiled from: Key.android.kt */
/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0016"}, d2 = {"Landroidx/compose/ui/input/key/Key;", "", "keyCode", "", "constructor-impl", "(J)J", "getKeyCode", "()J", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
public final class Key {
    private final long keyCode;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final androidx.compose.ui.input.key.Key.Companion INSTANCE = new androidx.compose.ui.input.key.Key.Companion(null);
    private static final long Unknown = androidx.compose.ui.input.key.Key_androidKt.Key(0);
    private static final long SoftLeft = androidx.compose.ui.input.key.Key_androidKt.Key(1);
    private static final long SoftRight = androidx.compose.ui.input.key.Key_androidKt.Key(2);
    private static final long Home = androidx.compose.ui.input.key.Key_androidKt.Key(3);
    private static final long Back = androidx.compose.ui.input.key.Key_androidKt.Key(4);
    private static final long Help = androidx.compose.ui.input.key.Key_androidKt.Key(259);
    private static final long NavigatePrevious = androidx.compose.ui.input.key.Key_androidKt.Key(260);
    private static final long NavigateNext = androidx.compose.ui.input.key.Key_androidKt.Key(261);
    private static final long NavigateIn = androidx.compose.ui.input.key.Key_androidKt.Key(262);
    private static final long NavigateOut = androidx.compose.ui.input.key.Key_androidKt.Key(263);
    private static final long SystemNavigationUp = androidx.compose.ui.input.key.Key_androidKt.Key(280);
    private static final long SystemNavigationDown = androidx.compose.ui.input.key.Key_androidKt.Key(281);
    private static final long SystemNavigationLeft = androidx.compose.ui.input.key.Key_androidKt.Key(282);
    private static final long SystemNavigationRight = androidx.compose.ui.input.key.Key_androidKt.Key(283);
    private static final long Call = androidx.compose.ui.input.key.Key_androidKt.Key(5);
    private static final long EndCall = androidx.compose.ui.input.key.Key_androidKt.Key(6);
    private static final long DirectionUp = androidx.compose.ui.input.key.Key_androidKt.Key(19);
    private static final long DirectionDown = androidx.compose.ui.input.key.Key_androidKt.Key(20);
    private static final long DirectionLeft = androidx.compose.ui.input.key.Key_androidKt.Key(21);
    private static final long DirectionRight = androidx.compose.ui.input.key.Key_androidKt.Key(22);
    private static final long DirectionCenter = androidx.compose.ui.input.key.Key_androidKt.Key(23);
    private static final long DirectionUpLeft = androidx.compose.ui.input.key.Key_androidKt.Key(268);
    private static final long DirectionDownLeft = androidx.compose.ui.input.key.Key_androidKt.Key(269);
    private static final long DirectionUpRight = androidx.compose.ui.input.key.Key_androidKt.Key(270);
    private static final long DirectionDownRight = androidx.compose.ui.input.key.Key_androidKt.Key(271);
    private static final long VolumeUp = androidx.compose.ui.input.key.Key_androidKt.Key(24);
    private static final long VolumeDown = androidx.compose.ui.input.key.Key_androidKt.Key(25);
    private static final long Power = androidx.compose.ui.input.key.Key_androidKt.Key(26);
    private static final long Camera = androidx.compose.ui.input.key.Key_androidKt.Key(27);
    private static final long Clear = androidx.compose.ui.input.key.Key_androidKt.Key(28);
    private static final long Zero = androidx.compose.ui.input.key.Key_androidKt.Key(7);
    private static final long One = androidx.compose.ui.input.key.Key_androidKt.Key(8);
    private static final long Two = androidx.compose.ui.input.key.Key_androidKt.Key(9);
    private static final long Three = androidx.compose.ui.input.key.Key_androidKt.Key(10);
    private static final long Four = androidx.compose.ui.input.key.Key_androidKt.Key(11);
    private static final long Five = androidx.compose.ui.input.key.Key_androidKt.Key(12);
    private static final long Six = androidx.compose.ui.input.key.Key_androidKt.Key(13);
    private static final long Seven = androidx.compose.ui.input.key.Key_androidKt.Key(14);
    private static final long Eight = androidx.compose.ui.input.key.Key_androidKt.Key(15);
    private static final long Nine = androidx.compose.ui.input.key.Key_androidKt.Key(16);
    private static final long Plus = androidx.compose.ui.input.key.Key_androidKt.Key(81);
    private static final long Minus = androidx.compose.ui.input.key.Key_androidKt.Key(69);
    private static final long Multiply = androidx.compose.ui.input.key.Key_androidKt.Key(17);
    private static final long Equals = androidx.compose.ui.input.key.Key_androidKt.Key(70);
    private static final long Pound = androidx.compose.ui.input.key.Key_androidKt.Key(18);
    private static final long A = androidx.compose.ui.input.key.Key_androidKt.Key(29);
    private static final long B = androidx.compose.ui.input.key.Key_androidKt.Key(30);
    private static final long C = androidx.compose.ui.input.key.Key_androidKt.Key(31);
    private static final long D = androidx.compose.ui.input.key.Key_androidKt.Key(32);
    private static final long E = androidx.compose.ui.input.key.Key_androidKt.Key(33);
    private static final long F = androidx.compose.ui.input.key.Key_androidKt.Key(34);
    private static final long G = androidx.compose.ui.input.key.Key_androidKt.Key(35);
    private static final long H = androidx.compose.ui.input.key.Key_androidKt.Key(36);
    private static final long I = androidx.compose.ui.input.key.Key_androidKt.Key(37);
    private static final long J = androidx.compose.ui.input.key.Key_androidKt.Key(38);
    private static final long K = androidx.compose.ui.input.key.Key_androidKt.Key(39);
    private static final long L = androidx.compose.ui.input.key.Key_androidKt.Key(40);
    private static final long M = androidx.compose.ui.input.key.Key_androidKt.Key(41);
    private static final long N = androidx.compose.ui.input.key.Key_androidKt.Key(42);
    private static final long O = androidx.compose.ui.input.key.Key_androidKt.Key(43);
    private static final long P = androidx.compose.ui.input.key.Key_androidKt.Key(44);
    private static final long Q = androidx.compose.ui.input.key.Key_androidKt.Key(45);
    private static final long R = androidx.compose.ui.input.key.Key_androidKt.Key(46);
    private static final long S = androidx.compose.ui.input.key.Key_androidKt.Key(47);
    private static final long T = androidx.compose.ui.input.key.Key_androidKt.Key(48);
    private static final long U = androidx.compose.ui.input.key.Key_androidKt.Key(49);
    private static final long V = androidx.compose.ui.input.key.Key_androidKt.Key(50);
    private static final long W = androidx.compose.ui.input.key.Key_androidKt.Key(51);
    private static final long X = androidx.compose.ui.input.key.Key_androidKt.Key(52);
    private static final long Y = androidx.compose.ui.input.key.Key_androidKt.Key(53);
    private static final long Z = androidx.compose.ui.input.key.Key_androidKt.Key(54);
    private static final long Comma = androidx.compose.ui.input.key.Key_androidKt.Key(55);
    private static final long Period = androidx.compose.ui.input.key.Key_androidKt.Key(56);
    private static final long AltLeft = androidx.compose.ui.input.key.Key_androidKt.Key(57);
    private static final long AltRight = androidx.compose.ui.input.key.Key_androidKt.Key(58);
    private static final long ShiftLeft = androidx.compose.ui.input.key.Key_androidKt.Key(59);
    private static final long ShiftRight = androidx.compose.ui.input.key.Key_androidKt.Key(60);
    private static final long Tab = androidx.compose.ui.input.key.Key_androidKt.Key(61);
    private static final long Spacebar = androidx.compose.ui.input.key.Key_androidKt.Key(62);
    private static final long Symbol = androidx.compose.ui.input.key.Key_androidKt.Key(63);
    private static final long Browser = androidx.compose.ui.input.key.Key_androidKt.Key(64);
    private static final long Envelope = androidx.compose.ui.input.key.Key_androidKt.Key(65);
    private static final long Enter = androidx.compose.ui.input.key.Key_androidKt.Key(66);
    private static final long Backspace = androidx.compose.ui.input.key.Key_androidKt.Key(67);
    private static final long Delete = androidx.compose.ui.input.key.Key_androidKt.Key(112);
    private static final long Escape = androidx.compose.ui.input.key.Key_androidKt.Key(111);
    private static final long CtrlLeft = androidx.compose.ui.input.key.Key_androidKt.Key(113);
    private static final long CtrlRight = androidx.compose.ui.input.key.Key_androidKt.Key(114);
    private static final long CapsLock = androidx.compose.ui.input.key.Key_androidKt.Key(115);
    private static final long ScrollLock = androidx.compose.ui.input.key.Key_androidKt.Key(116);
    private static final long MetaLeft = androidx.compose.ui.input.key.Key_androidKt.Key(117);
    private static final long MetaRight = androidx.compose.ui.input.key.Key_androidKt.Key(118);
    private static final long Function = androidx.compose.ui.input.key.Key_androidKt.Key(119);
    private static final long PrintScreen = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.compose.material3.MenuKt.InTransitionDuration);
    private static final long Break = androidx.compose.ui.input.key.Key_androidKt.Key(121);
    private static final long MoveHome = androidx.compose.ui.input.key.Key_androidKt.Key(122);
    private static final long MoveEnd = androidx.compose.ui.input.key.Key_androidKt.Key(123);
    private static final long Insert = androidx.compose.ui.input.key.Key_androidKt.Key(124);
    private static final long Cut = androidx.compose.ui.input.key.Key_androidKt.Key(277);
    private static final long Copy = androidx.compose.ui.input.key.Key_androidKt.Key(278);
    private static final long Paste = androidx.compose.ui.input.key.Key_androidKt.Key(279);
    private static final long Grave = androidx.compose.ui.input.key.Key_androidKt.Key(68);
    private static final long LeftBracket = androidx.compose.ui.input.key.Key_androidKt.Key(71);
    private static final long RightBracket = androidx.compose.ui.input.key.Key_androidKt.Key(72);
    private static final long Slash = androidx.compose.ui.input.key.Key_androidKt.Key(76);
    private static final long Backslash = androidx.compose.ui.input.key.Key_androidKt.Key(73);
    private static final long Semicolon = androidx.compose.ui.input.key.Key_androidKt.Key(74);
    private static final long Apostrophe = androidx.compose.ui.input.key.Key_androidKt.Key(75);
    private static final long At = androidx.compose.ui.input.key.Key_androidKt.Key(77);
    private static final long Number = androidx.compose.ui.input.key.Key_androidKt.Key(78);
    private static final long HeadsetHook = androidx.compose.ui.input.key.Key_androidKt.Key(79);
    private static final long Focus = androidx.compose.ui.input.key.Key_androidKt.Key(80);
    private static final long Menu = androidx.compose.ui.input.key.Key_androidKt.Key(82);
    private static final long Notification = androidx.compose.ui.input.key.Key_androidKt.Key(83);
    private static final long Search = androidx.compose.ui.input.key.Key_androidKt.Key(84);
    private static final long PageUp = androidx.compose.ui.input.key.Key_androidKt.Key(92);
    private static final long PageDown = androidx.compose.ui.input.key.Key_androidKt.Key(93);
    private static final long PictureSymbols = androidx.compose.ui.input.key.Key_androidKt.Key(94);
    private static final long SwitchCharset = androidx.compose.ui.input.key.Key_androidKt.Key(95);
    private static final long ButtonA = androidx.compose.ui.input.key.Key_androidKt.Key(96);
    private static final long ButtonB = androidx.compose.ui.input.key.Key_androidKt.Key(97);
    private static final long ButtonC = androidx.compose.ui.input.key.Key_androidKt.Key(98);
    private static final long ButtonX = androidx.compose.ui.input.key.Key_androidKt.Key(99);
    private static final long ButtonY = androidx.compose.ui.input.key.Key_androidKt.Key(100);
    private static final long ButtonZ = androidx.compose.ui.input.key.Key_androidKt.Key(101);
    private static final long ButtonL1 = androidx.compose.ui.input.key.Key_androidKt.Key(102);
    private static final long ButtonR1 = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.car.app.hardware.common.CarUnit.MILES_PER_HOUR);
    private static final long ButtonL2 = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.core.location.LocationRequestCompat.QUALITY_LOW_POWER);
    private static final long ButtonR2 = androidx.compose.ui.input.key.Key_androidKt.Key(105);
    private static final long ButtonThumbLeft = androidx.compose.ui.input.key.Key_androidKt.Key(106);
    private static final long ButtonThumbRight = androidx.compose.ui.input.key.Key_androidKt.Key(107);
    private static final long ButtonStart = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR);
    private static final long ButtonSelect = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.appcompat.app.AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY);
    private static final long ButtonMode = androidx.compose.ui.input.key.Key_androidKt.Key(110);
    private static final long Button1 = androidx.compose.ui.input.key.Key_androidKt.Key(188);
    private static final long Button2 = androidx.compose.ui.input.key.Key_androidKt.Key(189);
    private static final long Button3 = androidx.compose.ui.input.key.Key_androidKt.Key(190);
    private static final long Button4 = androidx.compose.ui.input.key.Key_androidKt.Key(191);
    private static final long Button5 = androidx.compose.ui.input.key.Key_androidKt.Key(192);
    private static final long Button6 = androidx.compose.ui.input.key.Key_androidKt.Key(193);
    private static final long Button7 = androidx.compose.ui.input.key.Key_androidKt.Key(194);
    private static final long Button8 = androidx.compose.ui.input.key.Key_androidKt.Key(195);
    private static final long Button9 = androidx.compose.ui.input.key.Key_androidKt.Key(196);
    private static final long Button10 = androidx.compose.ui.input.key.Key_androidKt.Key(197);
    private static final long Button11 = androidx.compose.ui.input.key.Key_androidKt.Key(198);
    private static final long Button12 = androidx.compose.ui.input.key.Key_androidKt.Key(199);
    private static final long Button13 = androidx.compose.ui.input.key.Key_androidKt.Key(200);
    private static final long Button14 = androidx.compose.ui.input.key.Key_androidKt.Key(201);
    private static final long Button15 = androidx.compose.ui.input.key.Key_androidKt.Key(202);
    private static final long Button16 = androidx.compose.ui.input.key.Key_androidKt.Key(203);
    private static final long Forward = androidx.compose.ui.input.key.Key_androidKt.Key(125);
    private static final long F1 = androidx.compose.ui.input.key.Key_androidKt.Key(131);
    private static final long F2 = androidx.compose.ui.input.key.Key_androidKt.Key(132);
    private static final long F3 = androidx.compose.ui.input.key.Key_androidKt.Key(133);
    private static final long F4 = androidx.compose.ui.input.key.Key_androidKt.Key(134);
    private static final long F5 = androidx.compose.ui.input.key.Key_androidKt.Key(135);
    private static final long F6 = androidx.compose.ui.input.key.Key_androidKt.Key(136);
    private static final long F7 = androidx.compose.ui.input.key.Key_androidKt.Key(137);
    private static final long F8 = androidx.compose.ui.input.key.Key_androidKt.Key(138);
    private static final long F9 = androidx.compose.ui.input.key.Key_androidKt.Key(139);
    private static final long F10 = androidx.compose.ui.input.key.Key_androidKt.Key(140);
    private static final long F11 = androidx.compose.ui.input.key.Key_androidKt.Key(141);
    private static final long F12 = androidx.compose.ui.input.key.Key_androidKt.Key(142);
    private static final long NumLock = androidx.compose.ui.input.key.Key_androidKt.Key(143);
    private static final long NumPad0 = androidx.compose.ui.input.key.Key_androidKt.Key(144);
    private static final long NumPad1 = androidx.compose.ui.input.key.Key_androidKt.Key(145);
    private static final long NumPad2 = androidx.compose.ui.input.key.Key_androidKt.Key(146);
    private static final long NumPad3 = androidx.compose.ui.input.key.Key_androidKt.Key(147);
    private static final long NumPad4 = androidx.compose.ui.input.key.Key_androidKt.Key(148);
    private static final long NumPad5 = androidx.compose.ui.input.key.Key_androidKt.Key(149);
    private static final long NumPad6 = androidx.compose.ui.input.key.Key_androidKt.Key(150);
    private static final long NumPad7 = androidx.compose.ui.input.key.Key_androidKt.Key(151);
    private static final long NumPad8 = androidx.compose.ui.input.key.Key_androidKt.Key(152);
    private static final long NumPad9 = androidx.compose.ui.input.key.Key_androidKt.Key(153);
    private static final long NumPadDivide = androidx.compose.ui.input.key.Key_androidKt.Key(154);
    private static final long NumPadMultiply = androidx.compose.ui.input.key.Key_androidKt.Key(155);
    private static final long NumPadSubtract = androidx.compose.ui.input.key.Key_androidKt.Key(156);
    private static final long NumPadAdd = androidx.compose.ui.input.key.Key_androidKt.Key(157);
    private static final long NumPadDot = androidx.compose.ui.input.key.Key_androidKt.Key(158);
    private static final long NumPadComma = androidx.compose.ui.input.key.Key_androidKt.Key(159);
    private static final long NumPadEnter = androidx.compose.ui.input.key.Key_androidKt.Key(160);
    private static final long NumPadEquals = androidx.compose.ui.input.key.Key_androidKt.Key(161);
    private static final long NumPadLeftParenthesis = androidx.compose.ui.input.key.Key_androidKt.Key(162);
    private static final long NumPadRightParenthesis = androidx.compose.ui.input.key.Key_androidKt.Key(163);
    private static final long MediaPlay = androidx.compose.ui.input.key.Key_androidKt.Key(okhttp3.internal.ws.WebSocketProtocol.PAYLOAD_SHORT);
    private static final long MediaPause = androidx.compose.ui.input.key.Key_androidKt.Key(127);
    private static final long MediaPlayPause = androidx.compose.ui.input.key.Key_androidKt.Key(85);
    private static final long MediaStop = androidx.compose.ui.input.key.Key_androidKt.Key(86);
    private static final long MediaRecord = androidx.compose.ui.input.key.Key_androidKt.Key(130);
    private static final long MediaNext = androidx.compose.ui.input.key.Key_androidKt.Key(87);
    private static final long MediaPrevious = androidx.compose.ui.input.key.Key_androidKt.Key(88);
    private static final long MediaRewind = androidx.compose.ui.input.key.Key_androidKt.Key(89);
    private static final long MediaFastForward = androidx.compose.ui.input.key.Key_androidKt.Key(90);
    private static final long MediaClose = androidx.compose.ui.input.key.Key_androidKt.Key(128);
    private static final long MediaAudioTrack = androidx.compose.ui.input.key.Key_androidKt.Key(222);
    private static final long MediaEject = androidx.compose.ui.input.key.Key_androidKt.Key(129);
    private static final long MediaTopMenu = androidx.compose.ui.input.key.Key_androidKt.Key(226);
    private static final long MediaSkipForward = androidx.compose.ui.input.key.Key_androidKt.Key(272);
    private static final long MediaSkipBackward = androidx.compose.ui.input.key.Key_androidKt.Key(273);
    private static final long MediaStepForward = androidx.compose.ui.input.key.Key_androidKt.Key(274);
    private static final long MediaStepBackward = androidx.compose.ui.input.key.Key_androidKt.Key(275);
    private static final long MicrophoneMute = androidx.compose.ui.input.key.Key_androidKt.Key(91);
    private static final long VolumeMute = androidx.compose.ui.input.key.Key_androidKt.Key(164);
    private static final long Info = androidx.compose.ui.input.key.Key_androidKt.Key(165);
    private static final long ChannelUp = androidx.compose.ui.input.key.Key_androidKt.Key(166);
    private static final long ChannelDown = androidx.compose.ui.input.key.Key_androidKt.Key(167);
    private static final long ZoomIn = androidx.compose.ui.input.key.Key_androidKt.Key(168);
    private static final long ZoomOut = androidx.compose.ui.input.key.Key_androidKt.Key(169);
    private static final long Tv = androidx.compose.ui.input.key.Key_androidKt.Key(170);
    private static final long Window = androidx.compose.ui.input.key.Key_androidKt.Key(171);
    private static final long Guide = androidx.compose.ui.input.key.Key_androidKt.Key(172);
    private static final long Dvr = androidx.compose.ui.input.key.Key_androidKt.Key(173);
    private static final long Bookmark = androidx.compose.ui.input.key.Key_androidKt.Key(174);
    private static final long Captions = androidx.compose.ui.input.key.Key_androidKt.Key(175);
    private static final long Settings = androidx.compose.ui.input.key.Key_androidKt.Key(176);
    private static final long TvPower = androidx.compose.ui.input.key.Key_androidKt.Key(177);
    private static final long TvInput = androidx.compose.ui.input.key.Key_androidKt.Key(178);
    private static final long SetTopBoxPower = androidx.compose.ui.input.key.Key_androidKt.Key(179);
    private static final long SetTopBoxInput = androidx.compose.ui.input.key.Key_androidKt.Key(com.j5evo.carlink.ui.view.Custom2ClusterGaugeView.MAX_SPEED);
    private static final long AvReceiverPower = androidx.compose.ui.input.key.Key_androidKt.Key(181);
    private static final long AvReceiverInput = androidx.compose.ui.input.key.Key_androidKt.Key(182);
    private static final long ProgramRed = androidx.compose.ui.input.key.Key_androidKt.Key(183);
    private static final long ProgramGreen = androidx.compose.ui.input.key.Key_androidKt.Key(184);
    private static final long ProgramYellow = androidx.compose.ui.input.key.Key_androidKt.Key(185);
    private static final long ProgramBlue = androidx.compose.ui.input.key.Key_androidKt.Key(186);
    private static final long AppSwitch = androidx.compose.ui.input.key.Key_androidKt.Key(187);
    private static final long LanguageSwitch = androidx.compose.ui.input.key.Key_androidKt.Key(204);
    private static final long MannerMode = androidx.compose.ui.input.key.Key_androidKt.Key(205);
    private static final long Toggle2D3D = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.compose.runtime.ComposerKt.referenceKey);
    private static final long Contacts = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.compose.runtime.ComposerKt.reuseKey);
    private static final long Calendar = androidx.compose.ui.input.key.Key_androidKt.Key(208);
    private static final long Music = androidx.compose.ui.input.key.Key_androidKt.Key(209);
    private static final long Calculator = androidx.compose.ui.input.key.Key_androidKt.Key(210);
    private static final long ZenkakuHankaru = androidx.compose.ui.input.key.Key_androidKt.Key(211);
    private static final long Eisu = androidx.compose.ui.input.key.Key_androidKt.Key(212);
    private static final long Muhenkan = androidx.compose.ui.input.key.Key_androidKt.Key(213);
    private static final long Henkan = androidx.compose.ui.input.key.Key_androidKt.Key(214);
    private static final long KatakanaHiragana = androidx.compose.ui.input.key.Key_androidKt.Key(215);
    private static final long Yen = androidx.compose.ui.input.key.Key_androidKt.Key(216);
    private static final long Ro = androidx.compose.ui.input.key.Key_androidKt.Key(217);
    private static final long Kana = androidx.compose.ui.input.key.Key_androidKt.Key(218);
    private static final long Assist = androidx.compose.ui.input.key.Key_androidKt.Key(219);
    private static final long BrightnessDown = androidx.compose.ui.input.key.Key_androidKt.Key(220);
    private static final long BrightnessUp = androidx.compose.ui.input.key.Key_androidKt.Key(221);
    private static final long Sleep = androidx.compose.ui.input.key.Key_androidKt.Key(223);
    private static final long WakeUp = androidx.compose.ui.input.key.Key_androidKt.Key(224);
    private static final long SoftSleep = androidx.compose.ui.input.key.Key_androidKt.Key(276);
    private static final long Pairing = androidx.compose.ui.input.key.Key_androidKt.Key(225);
    private static final long LastChannel = androidx.compose.ui.input.key.Key_androidKt.Key(229);
    private static final long TvDataService = androidx.compose.ui.input.key.Key_androidKt.Key(230);
    private static final long VoiceAssist = androidx.compose.ui.input.key.Key_androidKt.Key(231);
    private static final long TvRadioService = androidx.compose.ui.input.key.Key_androidKt.Key(232);
    private static final long TvTeletext = androidx.compose.ui.input.key.Key_androidKt.Key(233);
    private static final long TvNumberEntry = androidx.compose.ui.input.key.Key_androidKt.Key(234);
    private static final long TvTerrestrialAnalog = androidx.compose.ui.input.key.Key_androidKt.Key(235);
    private static final long TvTerrestrialDigital = androidx.compose.ui.input.key.Key_androidKt.Key(236);
    private static final long TvSatellite = androidx.compose.ui.input.key.Key_androidKt.Key(237);
    private static final long TvSatelliteBs = androidx.compose.ui.input.key.Key_androidKt.Key(238);
    private static final long TvSatelliteCs = androidx.compose.ui.input.key.Key_androidKt.Key(239);
    private static final long TvSatelliteService = androidx.compose.ui.input.key.Key_androidKt.Key(240);
    private static final long TvNetwork = androidx.compose.ui.input.key.Key_androidKt.Key(241);
    private static final long TvAntennaCable = androidx.compose.ui.input.key.Key_androidKt.Key(242);
    private static final long TvInputHdmi1 = androidx.compose.ui.input.key.Key_androidKt.Key(243);
    private static final long TvInputHdmi2 = androidx.compose.ui.input.key.Key_androidKt.Key(244);
    private static final long TvInputHdmi3 = androidx.compose.ui.input.key.Key_androidKt.Key(245);
    private static final long TvInputHdmi4 = androidx.compose.ui.input.key.Key_androidKt.Key(246);
    private static final long TvInputComposite1 = androidx.compose.ui.input.key.Key_androidKt.Key(247);
    private static final long TvInputComposite2 = androidx.compose.ui.input.key.Key_androidKt.Key(248);
    private static final long TvInputComponent1 = androidx.compose.ui.input.key.Key_androidKt.Key(249);
    private static final long TvInputComponent2 = androidx.compose.ui.input.key.Key_androidKt.Key(androidx.recyclerview.widget.ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION);
    private static final long TvInputVga1 = androidx.compose.ui.input.key.Key_androidKt.Key(251);
    private static final long TvAudioDescription = androidx.compose.ui.input.key.Key_androidKt.Key(252);
    private static final long TvAudioDescriptionMixingVolumeUp = androidx.compose.ui.input.key.Key_androidKt.Key(253);
    private static final long TvAudioDescriptionMixingVolumeDown = androidx.compose.ui.input.key.Key_androidKt.Key(254);
    private static final long TvZoomMode = androidx.compose.ui.input.key.Key_androidKt.Key(255);
    private static final long TvContentsMenu = androidx.compose.ui.input.key.Key_androidKt.Key(256);
    private static final long TvMediaContextMenu = androidx.compose.ui.input.key.Key_androidKt.Key(257);
    private static final long TvTimerProgramming = androidx.compose.ui.input.key.Key_androidKt.Key(258);
    private static final long StemPrimary = androidx.compose.ui.input.key.Key_androidKt.Key(264);
    private static final long Stem1 = androidx.compose.ui.input.key.Key_androidKt.Key(265);
    private static final long Stem2 = androidx.compose.ui.input.key.Key_androidKt.Key(266);
    private static final long Stem3 = androidx.compose.ui.input.key.Key_androidKt.Key(267);
    private static final long AllApps = androidx.compose.ui.input.key.Key_androidKt.Key(284);
    private static final long Refresh = androidx.compose.ui.input.key.Key_androidKt.Key(285);
    private static final long ThumbsUp = androidx.compose.ui.input.key.Key_androidKt.Key(286);
    private static final long ThumbsDown = androidx.compose.ui.input.key.Key_androidKt.Key(287);
    private static final long ProfileSwitch = androidx.compose.ui.input.key.Key_androidKt.Key(288);

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.input.key.Key m4171boximpl(long j) {
        return new androidx.compose.ui.input.key.Key(j);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m4172constructorimpl(long j) {
        return j;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m4173equalsimpl(long j, java.lang.Object obj) {
        return (obj instanceof androidx.compose.ui.input.key.Key) && j == ((androidx.compose.ui.input.key.Key) obj).m4177unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m4174equalsimpl0(long j, long j2) {
        return j == j2;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m4175hashCodeimpl(long j) {
        return java.lang.Long.hashCode(j);
    }

    public boolean equals(java.lang.Object obj) {
        return m4173equalsimpl(this.keyCode, obj);
    }

    public final long getKeyCode() {
        return this.keyCode;
    }

    public int hashCode() {
        return m4175hashCodeimpl(this.keyCode);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m4177unboximpl() {
        return this.keyCode;
    }

    /* JADX INFO: compiled from: Key.android.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0015\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0003\b¿\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001b\u0010\u0006R\u0019\u0010\u001c\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001d\u0010\u0006R\u0019\u0010\u001e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001f\u0010\u0006R\u0019\u0010 \u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b!\u0010\u0006R\u0019\u0010\"\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b#\u0010\u0006R\u0019\u0010$\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b%\u0010\u0006R\u0019\u0010&\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b'\u0010\u0006R\u0019\u0010(\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b)\u0010\u0006R\u0019\u0010*\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b+\u0010\u0006R\u0019\u0010,\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b-\u0010\u0006R\u0019\u0010.\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b/\u0010\u0006R\u0019\u00100\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b1\u0010\u0006R\u0019\u00102\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b3\u0010\u0006R\u0019\u00104\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b5\u0010\u0006R\u0019\u00106\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b7\u0010\u0006R\u0019\u00108\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b9\u0010\u0006R\u0019\u0010:\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b;\u0010\u0006R\u0019\u0010<\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b=\u0010\u0006R\u0019\u0010>\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b?\u0010\u0006R\u0019\u0010@\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bA\u0010\u0006R\u0019\u0010B\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bC\u0010\u0006R\u0019\u0010D\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bE\u0010\u0006R\u0019\u0010F\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bG\u0010\u0006R\u0019\u0010H\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bI\u0010\u0006R\u0019\u0010J\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bK\u0010\u0006R\u0019\u0010L\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bM\u0010\u0006R\u0019\u0010N\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bO\u0010\u0006R\u0019\u0010P\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bQ\u0010\u0006R\u0019\u0010R\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bS\u0010\u0006R\u0019\u0010T\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bU\u0010\u0006R\u0019\u0010V\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bW\u0010\u0006R\u0019\u0010X\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bY\u0010\u0006R\u0019\u0010Z\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b[\u0010\u0006R\u0019\u0010\\\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b]\u0010\u0006R\u0019\u0010^\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b_\u0010\u0006R\u0019\u0010`\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\ba\u0010\u0006R\u0019\u0010b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bc\u0010\u0006R\u0019\u0010d\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\be\u0010\u0006R\u0019\u0010f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bg\u0010\u0006R\u0019\u0010h\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bi\u0010\u0006R\u0019\u0010j\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bk\u0010\u0006R\u0019\u0010l\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bm\u0010\u0006R\u0019\u0010n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bo\u0010\u0006R\u0019\u0010p\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bq\u0010\u0006R\u0019\u0010r\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bs\u0010\u0006R\u0019\u0010t\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bu\u0010\u0006R\u0019\u0010v\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\bw\u0010\u0006R\u0019\u0010x\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\by\u0010\u0006R\u0019\u0010z\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b{\u0010\u0006R\u0019\u0010|\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b}\u0010\u0006R\u0019\u0010~\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u007f\u0010\u0006R\u001b\u0010\u0080\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0081\u0001\u0010\u0006R\u001b\u0010\u0082\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0083\u0001\u0010\u0006R\u001b\u0010\u0084\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0085\u0001\u0010\u0006R\u001b\u0010\u0086\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0087\u0001\u0010\u0006R\u001b\u0010\u0088\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0089\u0001\u0010\u0006R\u001b\u0010\u008a\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008b\u0001\u0010\u0006R\u001b\u0010\u008c\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008d\u0001\u0010\u0006R\u001b\u0010\u008e\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008f\u0001\u0010\u0006R\u001b\u0010\u0090\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0091\u0001\u0010\u0006R\u001b\u0010\u0092\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0093\u0001\u0010\u0006R\u001b\u0010\u0094\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0095\u0001\u0010\u0006R\u001b\u0010\u0096\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0097\u0001\u0010\u0006R\u001b\u0010\u0098\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0099\u0001\u0010\u0006R\u001b\u0010\u009a\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009b\u0001\u0010\u0006R\u001b\u0010\u009c\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009d\u0001\u0010\u0006R\u001b\u0010\u009e\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009f\u0001\u0010\u0006R\u001b\u0010 \u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¡\u0001\u0010\u0006R\u001b\u0010¢\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b£\u0001\u0010\u0006R\u001b\u0010¤\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¥\u0001\u0010\u0006R\u001b\u0010¦\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b§\u0001\u0010\u0006R\u001b\u0010¨\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b©\u0001\u0010\u0006R\u001b\u0010ª\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b«\u0001\u0010\u0006R\u001b\u0010¬\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u00ad\u0001\u0010\u0006R\u001b\u0010®\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¯\u0001\u0010\u0006R\u001b\u0010°\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b±\u0001\u0010\u0006R\u001b\u0010²\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b³\u0001\u0010\u0006R\u001b\u0010´\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bµ\u0001\u0010\u0006R\u001b\u0010¶\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b·\u0001\u0010\u0006R\u001b\u0010¸\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¹\u0001\u0010\u0006R\u001b\u0010º\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b»\u0001\u0010\u0006R\u001b\u0010¼\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b½\u0001\u0010\u0006R\u001b\u0010¾\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¿\u0001\u0010\u0006R\u001b\u0010À\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÁ\u0001\u0010\u0006R\u001b\u0010Â\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÃ\u0001\u0010\u0006R\u001b\u0010Ä\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÅ\u0001\u0010\u0006R\u001b\u0010Æ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÇ\u0001\u0010\u0006R\u001b\u0010È\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÉ\u0001\u0010\u0006R\u001b\u0010Ê\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bË\u0001\u0010\u0006R\u001b\u0010Ì\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÍ\u0001\u0010\u0006R\u001b\u0010Î\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÏ\u0001\u0010\u0006R\u001b\u0010Ð\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÑ\u0001\u0010\u0006R\u001b\u0010Ò\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÓ\u0001\u0010\u0006R\u001b\u0010Ô\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÕ\u0001\u0010\u0006R\u001b\u0010Ö\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b×\u0001\u0010\u0006R\u001b\u0010Ø\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÙ\u0001\u0010\u0006R\u001b\u0010Ú\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÛ\u0001\u0010\u0006R\u001b\u0010Ü\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÝ\u0001\u0010\u0006R\u001b\u0010Þ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bß\u0001\u0010\u0006R\u001b\u0010à\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bá\u0001\u0010\u0006R\u001b\u0010â\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bã\u0001\u0010\u0006R\u001b\u0010ä\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bå\u0001\u0010\u0006R\u001b\u0010æ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bç\u0001\u0010\u0006R\u001b\u0010è\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bé\u0001\u0010\u0006R\u001b\u0010ê\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bë\u0001\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bì\u0001\u0010\u0006R\u001b\u0010í\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bî\u0001\u0010\u0006R\u001b\u0010ï\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bð\u0001\u0010\u0006R\u001b\u0010ñ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bò\u0001\u0010\u0006R\u001b\u0010ó\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bô\u0001\u0010\u0006R\u001b\u0010õ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bö\u0001\u0010\u0006R\u001b\u0010÷\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bø\u0001\u0010\u0006R\u001b\u0010ù\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bú\u0001\u0010\u0006R\u001b\u0010û\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bü\u0001\u0010\u0006R\u001b\u0010ý\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bþ\u0001\u0010\u0006R\u001b\u0010ÿ\u0001\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0080\u0002\u0010\u0006R\u001b\u0010\u0081\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0082\u0002\u0010\u0006R\u001b\u0010\u0083\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0084\u0002\u0010\u0006R\u001b\u0010\u0085\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0086\u0002\u0010\u0006R\u001b\u0010\u0087\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0088\u0002\u0010\u0006R\u001b\u0010\u0089\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008a\u0002\u0010\u0006R\u001b\u0010\u008b\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008c\u0002\u0010\u0006R\u001b\u0010\u008d\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008e\u0002\u0010\u0006R\u001b\u0010\u008f\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0090\u0002\u0010\u0006R\u001b\u0010\u0091\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0092\u0002\u0010\u0006R\u001b\u0010\u0093\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0094\u0002\u0010\u0006R\u001b\u0010\u0095\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0096\u0002\u0010\u0006R\u001b\u0010\u0097\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0098\u0002\u0010\u0006R\u001b\u0010\u0099\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009a\u0002\u0010\u0006R\u001b\u0010\u009b\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009c\u0002\u0010\u0006R\u001b\u0010\u009d\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009e\u0002\u0010\u0006R\u001b\u0010\u009f\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b \u0002\u0010\u0006R\u001b\u0010¡\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¢\u0002\u0010\u0006R\u001b\u0010£\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¤\u0002\u0010\u0006R\u001b\u0010¥\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¦\u0002\u0010\u0006R\u001b\u0010§\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¨\u0002\u0010\u0006R\u001b\u0010©\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bª\u0002\u0010\u0006R\u001b\u0010«\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¬\u0002\u0010\u0006R\u001b\u0010\u00ad\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b®\u0002\u0010\u0006R\u001b\u0010¯\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b°\u0002\u0010\u0006R\u001b\u0010±\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b²\u0002\u0010\u0006R\u001b\u0010³\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b´\u0002\u0010\u0006R\u001b\u0010µ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¶\u0002\u0010\u0006R\u001b\u0010·\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¸\u0002\u0010\u0006R\u001b\u0010¹\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bº\u0002\u0010\u0006R\u001b\u0010»\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¼\u0002\u0010\u0006R\u001b\u0010½\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¾\u0002\u0010\u0006R\u001b\u0010¿\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÀ\u0002\u0010\u0006R\u001b\u0010Á\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÂ\u0002\u0010\u0006R\u001b\u0010Ã\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÄ\u0002\u0010\u0006R\u001b\u0010Å\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÆ\u0002\u0010\u0006R\u001b\u0010Ç\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÈ\u0002\u0010\u0006R\u001b\u0010É\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÊ\u0002\u0010\u0006R\u001b\u0010Ë\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÌ\u0002\u0010\u0006R\u001b\u0010Í\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÎ\u0002\u0010\u0006R\u001b\u0010Ï\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÐ\u0002\u0010\u0006R\u001b\u0010Ñ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÒ\u0002\u0010\u0006R\u001b\u0010Ó\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÔ\u0002\u0010\u0006R\u001b\u0010Õ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÖ\u0002\u0010\u0006R\u001b\u0010×\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bØ\u0002\u0010\u0006R\u001b\u0010Ù\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÚ\u0002\u0010\u0006R\u001b\u0010Û\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÜ\u0002\u0010\u0006R\u001b\u0010Ý\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÞ\u0002\u0010\u0006R\u001b\u0010ß\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bà\u0002\u0010\u0006R\u001b\u0010á\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bâ\u0002\u0010\u0006R\u001b\u0010ã\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bä\u0002\u0010\u0006R\u001b\u0010å\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bæ\u0002\u0010\u0006R\u001b\u0010ç\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bè\u0002\u0010\u0006R\u001b\u0010é\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bê\u0002\u0010\u0006R\u001b\u0010ë\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bì\u0002\u0010\u0006R\u001b\u0010í\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bî\u0002\u0010\u0006R\u001b\u0010ï\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bð\u0002\u0010\u0006R\u001b\u0010ñ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bò\u0002\u0010\u0006R\u001b\u0010ó\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bô\u0002\u0010\u0006R\u001b\u0010õ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bö\u0002\u0010\u0006R\u001b\u0010÷\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bø\u0002\u0010\u0006R\u001b\u0010ù\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bú\u0002\u0010\u0006R\u001b\u0010û\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bü\u0002\u0010\u0006R\u001b\u0010ý\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bþ\u0002\u0010\u0006R\u001b\u0010ÿ\u0002\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0080\u0003\u0010\u0006R\u001b\u0010\u0081\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0082\u0003\u0010\u0006R\u001b\u0010\u0083\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0084\u0003\u0010\u0006R\u001b\u0010\u0085\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0086\u0003\u0010\u0006R\u001b\u0010\u0087\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0088\u0003\u0010\u0006R\u001b\u0010\u0089\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008a\u0003\u0010\u0006R\u001b\u0010\u008b\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008c\u0003\u0010\u0006R\u001b\u0010\u008d\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008e\u0003\u0010\u0006R\u001b\u0010\u008f\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0090\u0003\u0010\u0006R\u001b\u0010\u0091\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0092\u0003\u0010\u0006R\u001b\u0010\u0093\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0094\u0003\u0010\u0006R\u001b\u0010\u0095\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0096\u0003\u0010\u0006R\u001b\u0010\u0097\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0098\u0003\u0010\u0006R\u001b\u0010\u0099\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009a\u0003\u0010\u0006R\u001b\u0010\u009b\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009c\u0003\u0010\u0006R\u001b\u0010\u009d\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009e\u0003\u0010\u0006R\u001b\u0010\u009f\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b \u0003\u0010\u0006R\u001b\u0010¡\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¢\u0003\u0010\u0006R\u001b\u0010£\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¤\u0003\u0010\u0006R\u001b\u0010¥\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¦\u0003\u0010\u0006R\u001b\u0010§\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¨\u0003\u0010\u0006R\u001b\u0010©\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bª\u0003\u0010\u0006R\u001b\u0010«\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¬\u0003\u0010\u0006R\u001b\u0010\u00ad\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b®\u0003\u0010\u0006R\u001b\u0010¯\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b°\u0003\u0010\u0006R\u001b\u0010±\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b²\u0003\u0010\u0006R\u001b\u0010³\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b´\u0003\u0010\u0006R\u001b\u0010µ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¶\u0003\u0010\u0006R\u001b\u0010·\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¸\u0003\u0010\u0006R\u001b\u0010¹\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bº\u0003\u0010\u0006R\u001b\u0010»\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¼\u0003\u0010\u0006R\u001b\u0010½\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¾\u0003\u0010\u0006R\u001b\u0010¿\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÀ\u0003\u0010\u0006R\u001b\u0010Á\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÂ\u0003\u0010\u0006R\u001b\u0010Ã\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÄ\u0003\u0010\u0006R\u001b\u0010Å\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÆ\u0003\u0010\u0006R\u001b\u0010Ç\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÈ\u0003\u0010\u0006R\u001b\u0010É\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÊ\u0003\u0010\u0006R\u001b\u0010Ë\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÌ\u0003\u0010\u0006R\u001b\u0010Í\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÎ\u0003\u0010\u0006R\u001b\u0010Ï\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÐ\u0003\u0010\u0006R\u001b\u0010Ñ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÒ\u0003\u0010\u0006R\u001b\u0010Ó\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÔ\u0003\u0010\u0006R\u001b\u0010Õ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÖ\u0003\u0010\u0006R\u001b\u0010×\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bØ\u0003\u0010\u0006R\u001b\u0010Ù\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÚ\u0003\u0010\u0006R\u001b\u0010Û\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÜ\u0003\u0010\u0006R\u001b\u0010Ý\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÞ\u0003\u0010\u0006R\u001b\u0010ß\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bà\u0003\u0010\u0006R\u001b\u0010á\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bâ\u0003\u0010\u0006R\u001b\u0010ã\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bä\u0003\u0010\u0006R\u001b\u0010å\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bæ\u0003\u0010\u0006R\u001b\u0010ç\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bè\u0003\u0010\u0006R\u001b\u0010é\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bê\u0003\u0010\u0006R\u001b\u0010ë\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bì\u0003\u0010\u0006R\u001b\u0010í\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bî\u0003\u0010\u0006R\u001b\u0010ï\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bð\u0003\u0010\u0006R\u001b\u0010ñ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bò\u0003\u0010\u0006R\u001b\u0010ó\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bô\u0003\u0010\u0006R\u001b\u0010õ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bö\u0003\u0010\u0006R\u001b\u0010÷\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bø\u0003\u0010\u0006R\u001b\u0010ù\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bú\u0003\u0010\u0006R\u001b\u0010û\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bü\u0003\u0010\u0006R\u001b\u0010ý\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bþ\u0003\u0010\u0006R\u001b\u0010ÿ\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0080\u0004\u0010\u0006R\u001b\u0010\u0081\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0082\u0004\u0010\u0006R\u001b\u0010\u0083\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0084\u0004\u0010\u0006R\u001b\u0010\u0085\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0086\u0004\u0010\u0006R\u001b\u0010\u0087\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0088\u0004\u0010\u0006R\u001b\u0010\u0089\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008a\u0004\u0010\u0006R\u001b\u0010\u008b\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008c\u0004\u0010\u0006R\u001b\u0010\u008d\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u008e\u0004\u0010\u0006R\u001b\u0010\u008f\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0090\u0004\u0010\u0006R\u001b\u0010\u0091\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0092\u0004\u0010\u0006R\u001b\u0010\u0093\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0094\u0004\u0010\u0006R\u001b\u0010\u0095\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0096\u0004\u0010\u0006R\u001b\u0010\u0097\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u0098\u0004\u0010\u0006R\u001b\u0010\u0099\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009a\u0004\u0010\u0006R\u001b\u0010\u009b\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009c\u0004\u0010\u0006R\u001b\u0010\u009d\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b\u009e\u0004\u0010\u0006R\u001b\u0010\u009f\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b \u0004\u0010\u0006R\u001b\u0010¡\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¢\u0004\u0010\u0006R\u001b\u0010£\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¤\u0004\u0010\u0006R\u001b\u0010¥\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¦\u0004\u0010\u0006R\u001b\u0010§\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¨\u0004\u0010\u0006R\u001b\u0010©\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bª\u0004\u0010\u0006R\u001b\u0010«\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¬\u0004\u0010\u0006R\u001b\u0010\u00ad\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b®\u0004\u0010\u0006R\u001b\u0010¯\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b°\u0004\u0010\u0006R\u001b\u0010±\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b²\u0004\u0010\u0006R\u001b\u0010³\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b´\u0004\u0010\u0006R\u001b\u0010µ\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¶\u0004\u0010\u0006R\u001b\u0010·\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¸\u0004\u0010\u0006R\u001b\u0010¹\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bº\u0004\u0010\u0006R\u001b\u0010»\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¼\u0004\u0010\u0006R\u001b\u0010½\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\b¾\u0004\u0010\u0006R\u001b\u0010¿\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÀ\u0004\u0010\u0006R\u001b\u0010Á\u0004\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000b\n\u0002\u0010\u0007\u001a\u0005\bÂ\u0004\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006Ã\u0004"}, d2 = {"Landroidx/compose/ui/input/key/Key$Companion;", "", "()V", "A", "Landroidx/compose/ui/input/key/Key;", "getA-EK5gGoQ", "()J", "J", "AllApps", "getAllApps-EK5gGoQ", "AltLeft", "getAltLeft-EK5gGoQ", "AltRight", "getAltRight-EK5gGoQ", "Apostrophe", "getApostrophe-EK5gGoQ", "AppSwitch", "getAppSwitch-EK5gGoQ", "Assist", "getAssist-EK5gGoQ", "At", "getAt-EK5gGoQ", "AvReceiverInput", "getAvReceiverInput-EK5gGoQ", "AvReceiverPower", "getAvReceiverPower-EK5gGoQ", "B", "getB-EK5gGoQ", "Back", "getBack-EK5gGoQ", "Backslash", "getBackslash-EK5gGoQ", "Backspace", "getBackspace-EK5gGoQ", "Bookmark", "getBookmark-EK5gGoQ", "Break", "getBreak-EK5gGoQ", "BrightnessDown", "getBrightnessDown-EK5gGoQ", "BrightnessUp", "getBrightnessUp-EK5gGoQ", "Browser", "getBrowser-EK5gGoQ", "Button1", "getButton1-EK5gGoQ", "Button10", "getButton10-EK5gGoQ", "Button11", "getButton11-EK5gGoQ", "Button12", "getButton12-EK5gGoQ", "Button13", "getButton13-EK5gGoQ", "Button14", "getButton14-EK5gGoQ", "Button15", "getButton15-EK5gGoQ", "Button16", "getButton16-EK5gGoQ", "Button2", "getButton2-EK5gGoQ", "Button3", "getButton3-EK5gGoQ", "Button4", "getButton4-EK5gGoQ", "Button5", "getButton5-EK5gGoQ", "Button6", "getButton6-EK5gGoQ", "Button7", "getButton7-EK5gGoQ", "Button8", "getButton8-EK5gGoQ", "Button9", "getButton9-EK5gGoQ", "ButtonA", "getButtonA-EK5gGoQ", "ButtonB", "getButtonB-EK5gGoQ", "ButtonC", "getButtonC-EK5gGoQ", "ButtonL1", "getButtonL1-EK5gGoQ", "ButtonL2", "getButtonL2-EK5gGoQ", "ButtonMode", "getButtonMode-EK5gGoQ", "ButtonR1", "getButtonR1-EK5gGoQ", "ButtonR2", "getButtonR2-EK5gGoQ", "ButtonSelect", "getButtonSelect-EK5gGoQ", "ButtonStart", "getButtonStart-EK5gGoQ", "ButtonThumbLeft", "getButtonThumbLeft-EK5gGoQ", "ButtonThumbRight", "getButtonThumbRight-EK5gGoQ", "ButtonX", "getButtonX-EK5gGoQ", "ButtonY", "getButtonY-EK5gGoQ", "ButtonZ", "getButtonZ-EK5gGoQ", "C", "getC-EK5gGoQ", "Calculator", "getCalculator-EK5gGoQ", "Calendar", "getCalendar-EK5gGoQ", "Call", "getCall-EK5gGoQ", "Camera", "getCamera-EK5gGoQ", "CapsLock", "getCapsLock-EK5gGoQ", "Captions", "getCaptions-EK5gGoQ", "ChannelDown", "getChannelDown-EK5gGoQ", "ChannelUp", "getChannelUp-EK5gGoQ", "Clear", "getClear-EK5gGoQ", "Comma", "getComma-EK5gGoQ", "Contacts", "getContacts-EK5gGoQ", "Copy", "getCopy-EK5gGoQ", "CtrlLeft", "getCtrlLeft-EK5gGoQ", "CtrlRight", "getCtrlRight-EK5gGoQ", "Cut", "getCut-EK5gGoQ", "D", "getD-EK5gGoQ", "Delete", "getDelete-EK5gGoQ", "DirectionCenter", "getDirectionCenter-EK5gGoQ", "DirectionDown", "getDirectionDown-EK5gGoQ", "DirectionDownLeft", "getDirectionDownLeft-EK5gGoQ", "DirectionDownRight", "getDirectionDownRight-EK5gGoQ", "DirectionLeft", "getDirectionLeft-EK5gGoQ", "DirectionRight", "getDirectionRight-EK5gGoQ", "DirectionUp", "getDirectionUp-EK5gGoQ", "DirectionUpLeft", "getDirectionUpLeft-EK5gGoQ", "DirectionUpRight", "getDirectionUpRight-EK5gGoQ", "Dvr", "getDvr-EK5gGoQ", "E", "getE-EK5gGoQ", "Eight", "getEight-EK5gGoQ", "Eisu", "getEisu-EK5gGoQ", "EndCall", "getEndCall-EK5gGoQ", "Enter", "getEnter-EK5gGoQ", "Envelope", "getEnvelope-EK5gGoQ", "Equals", "getEquals-EK5gGoQ", "Escape", "getEscape-EK5gGoQ", "F", "getF-EK5gGoQ", "F1", "getF1-EK5gGoQ", "F10", "getF10-EK5gGoQ", "F11", "getF11-EK5gGoQ", "F12", "getF12-EK5gGoQ", "F2", "getF2-EK5gGoQ", "F3", "getF3-EK5gGoQ", "F4", "getF4-EK5gGoQ", "F5", "getF5-EK5gGoQ", "F6", "getF6-EK5gGoQ", "F7", "getF7-EK5gGoQ", "F8", "getF8-EK5gGoQ", "F9", "getF9-EK5gGoQ", "Five", "getFive-EK5gGoQ", "Focus", "getFocus-EK5gGoQ", "Forward", "getForward-EK5gGoQ", "Four", "getFour-EK5gGoQ", "Function", "getFunction-EK5gGoQ", "G", "getG-EK5gGoQ", "Grave", "getGrave-EK5gGoQ", "Guide", "getGuide-EK5gGoQ", "H", "getH-EK5gGoQ", "HeadsetHook", "getHeadsetHook-EK5gGoQ", "Help", "getHelp-EK5gGoQ", "Henkan", "getHenkan-EK5gGoQ", "Home", "getHome-EK5gGoQ", "I", "getI-EK5gGoQ", "Info", "getInfo-EK5gGoQ", "Insert", "getInsert-EK5gGoQ", "getJ-EK5gGoQ", "K", "getK-EK5gGoQ", "Kana", "getKana-EK5gGoQ", "KatakanaHiragana", "getKatakanaHiragana-EK5gGoQ", "L", "getL-EK5gGoQ", "LanguageSwitch", "getLanguageSwitch-EK5gGoQ", "LastChannel", "getLastChannel-EK5gGoQ", "LeftBracket", "getLeftBracket-EK5gGoQ", "M", "getM-EK5gGoQ", "MannerMode", "getMannerMode-EK5gGoQ", "MediaAudioTrack", "getMediaAudioTrack-EK5gGoQ", "MediaClose", "getMediaClose-EK5gGoQ", "MediaEject", "getMediaEject-EK5gGoQ", "MediaFastForward", "getMediaFastForward-EK5gGoQ", "MediaNext", "getMediaNext-EK5gGoQ", "MediaPause", "getMediaPause-EK5gGoQ", "MediaPlay", "getMediaPlay-EK5gGoQ", "MediaPlayPause", "getMediaPlayPause-EK5gGoQ", "MediaPrevious", "getMediaPrevious-EK5gGoQ", "MediaRecord", "getMediaRecord-EK5gGoQ", "MediaRewind", "getMediaRewind-EK5gGoQ", "MediaSkipBackward", "getMediaSkipBackward-EK5gGoQ", "MediaSkipForward", "getMediaSkipForward-EK5gGoQ", "MediaStepBackward", "getMediaStepBackward-EK5gGoQ", "MediaStepForward", "getMediaStepForward-EK5gGoQ", "MediaStop", "getMediaStop-EK5gGoQ", "MediaTopMenu", "getMediaTopMenu-EK5gGoQ", "Menu", "getMenu-EK5gGoQ", "MetaLeft", "getMetaLeft-EK5gGoQ", "MetaRight", "getMetaRight-EK5gGoQ", "MicrophoneMute", "getMicrophoneMute-EK5gGoQ", "Minus", "getMinus-EK5gGoQ", "MoveEnd", "getMoveEnd-EK5gGoQ", "MoveHome", "getMoveHome-EK5gGoQ", "Muhenkan", "getMuhenkan-EK5gGoQ", "Multiply", "getMultiply-EK5gGoQ", "Music", "getMusic-EK5gGoQ", "N", "getN-EK5gGoQ", "NavigateIn", "getNavigateIn-EK5gGoQ", "NavigateNext", "getNavigateNext-EK5gGoQ", "NavigateOut", "getNavigateOut-EK5gGoQ", "NavigatePrevious", "getNavigatePrevious-EK5gGoQ", "Nine", "getNine-EK5gGoQ", "Notification", "getNotification-EK5gGoQ", "NumLock", "getNumLock-EK5gGoQ", "NumPad0", "getNumPad0-EK5gGoQ", "NumPad1", "getNumPad1-EK5gGoQ", "NumPad2", "getNumPad2-EK5gGoQ", "NumPad3", "getNumPad3-EK5gGoQ", "NumPad4", "getNumPad4-EK5gGoQ", "NumPad5", "getNumPad5-EK5gGoQ", "NumPad6", "getNumPad6-EK5gGoQ", "NumPad7", "getNumPad7-EK5gGoQ", "NumPad8", "getNumPad8-EK5gGoQ", "NumPad9", "getNumPad9-EK5gGoQ", "NumPadAdd", "getNumPadAdd-EK5gGoQ", "NumPadComma", "getNumPadComma-EK5gGoQ", "NumPadDivide", "getNumPadDivide-EK5gGoQ", "NumPadDot", "getNumPadDot-EK5gGoQ", "NumPadEnter", "getNumPadEnter-EK5gGoQ", "NumPadEquals", "getNumPadEquals-EK5gGoQ", "NumPadLeftParenthesis", "getNumPadLeftParenthesis-EK5gGoQ", "NumPadMultiply", "getNumPadMultiply-EK5gGoQ", "NumPadRightParenthesis", "getNumPadRightParenthesis-EK5gGoQ", "NumPadSubtract", "getNumPadSubtract-EK5gGoQ", "Number", "getNumber-EK5gGoQ", "O", "getO-EK5gGoQ", "One", "getOne-EK5gGoQ", "P", "getP-EK5gGoQ", "PageDown", "getPageDown-EK5gGoQ", "PageUp", "getPageUp-EK5gGoQ", "Pairing", "getPairing-EK5gGoQ", "Paste", "getPaste-EK5gGoQ", "Period", "getPeriod-EK5gGoQ", "PictureSymbols", "getPictureSymbols-EK5gGoQ", "Plus", "getPlus-EK5gGoQ", "Pound", "getPound-EK5gGoQ", "Power", "getPower-EK5gGoQ", "PrintScreen", "getPrintScreen-EK5gGoQ", "ProfileSwitch", "getProfileSwitch-EK5gGoQ", "ProgramBlue", "getProgramBlue-EK5gGoQ", "ProgramGreen", "getProgramGreen-EK5gGoQ", "ProgramRed", "getProgramRed-EK5gGoQ", "ProgramYellow", "getProgramYellow-EK5gGoQ", "Q", "getQ-EK5gGoQ", "R", "getR-EK5gGoQ", com.google.common.net.HttpHeaders.REFRESH, "getRefresh-EK5gGoQ", "RightBracket", "getRightBracket-EK5gGoQ", "Ro", "getRo-EK5gGoQ", "S", "getS-EK5gGoQ", "ScrollLock", "getScrollLock-EK5gGoQ", "Search", "getSearch-EK5gGoQ", "Semicolon", "getSemicolon-EK5gGoQ", "SetTopBoxInput", "getSetTopBoxInput-EK5gGoQ", "SetTopBoxPower", "getSetTopBoxPower-EK5gGoQ", "Settings", "getSettings-EK5gGoQ", "Seven", "getSeven-EK5gGoQ", "ShiftLeft", "getShiftLeft-EK5gGoQ", "ShiftRight", "getShiftRight-EK5gGoQ", "Six", "getSix-EK5gGoQ", "Slash", "getSlash-EK5gGoQ", "Sleep", "getSleep-EK5gGoQ", "SoftLeft", "getSoftLeft-EK5gGoQ", "SoftRight", "getSoftRight-EK5gGoQ", "SoftSleep", "getSoftSleep-EK5gGoQ", "Spacebar", "getSpacebar-EK5gGoQ", "Stem1", "getStem1-EK5gGoQ", "Stem2", "getStem2-EK5gGoQ", "Stem3", "getStem3-EK5gGoQ", "StemPrimary", "getStemPrimary-EK5gGoQ", "SwitchCharset", "getSwitchCharset-EK5gGoQ", "Symbol", "getSymbol-EK5gGoQ", "SystemNavigationDown", "getSystemNavigationDown-EK5gGoQ", "SystemNavigationLeft", "getSystemNavigationLeft-EK5gGoQ", "SystemNavigationRight", "getSystemNavigationRight-EK5gGoQ", "SystemNavigationUp", "getSystemNavigationUp-EK5gGoQ", "T", "getT-EK5gGoQ", "Tab", "getTab-EK5gGoQ", "Three", "getThree-EK5gGoQ", "ThumbsDown", "getThumbsDown-EK5gGoQ", "ThumbsUp", "getThumbsUp-EK5gGoQ", "Toggle2D3D", "getToggle2D3D-EK5gGoQ", "Tv", "getTv-EK5gGoQ", "TvAntennaCable", "getTvAntennaCable-EK5gGoQ", "TvAudioDescription", "getTvAudioDescription-EK5gGoQ", "TvAudioDescriptionMixingVolumeDown", "getTvAudioDescriptionMixingVolumeDown-EK5gGoQ", "TvAudioDescriptionMixingVolumeUp", "getTvAudioDescriptionMixingVolumeUp-EK5gGoQ", "TvContentsMenu", "getTvContentsMenu-EK5gGoQ", "TvDataService", "getTvDataService-EK5gGoQ", "TvInput", "getTvInput-EK5gGoQ", "TvInputComponent1", "getTvInputComponent1-EK5gGoQ", "TvInputComponent2", "getTvInputComponent2-EK5gGoQ", "TvInputComposite1", "getTvInputComposite1-EK5gGoQ", "TvInputComposite2", "getTvInputComposite2-EK5gGoQ", "TvInputHdmi1", "getTvInputHdmi1-EK5gGoQ", "TvInputHdmi2", "getTvInputHdmi2-EK5gGoQ", "TvInputHdmi3", "getTvInputHdmi3-EK5gGoQ", "TvInputHdmi4", "getTvInputHdmi4-EK5gGoQ", "TvInputVga1", "getTvInputVga1-EK5gGoQ", "TvMediaContextMenu", "getTvMediaContextMenu-EK5gGoQ", "TvNetwork", "getTvNetwork-EK5gGoQ", "TvNumberEntry", "getTvNumberEntry-EK5gGoQ", "TvPower", "getTvPower-EK5gGoQ", "TvRadioService", "getTvRadioService-EK5gGoQ", "TvSatellite", "getTvSatellite-EK5gGoQ", "TvSatelliteBs", "getTvSatelliteBs-EK5gGoQ", "TvSatelliteCs", "getTvSatelliteCs-EK5gGoQ", "TvSatelliteService", "getTvSatelliteService-EK5gGoQ", "TvTeletext", "getTvTeletext-EK5gGoQ", "TvTerrestrialAnalog", "getTvTerrestrialAnalog-EK5gGoQ", "TvTerrestrialDigital", "getTvTerrestrialDigital-EK5gGoQ", "TvTimerProgramming", "getTvTimerProgramming-EK5gGoQ", "TvZoomMode", "getTvZoomMode-EK5gGoQ", "Two", "getTwo-EK5gGoQ", "U", "getU-EK5gGoQ", "Unknown", "getUnknown-EK5gGoQ", "V", "getV-EK5gGoQ", "VoiceAssist", "getVoiceAssist-EK5gGoQ", "VolumeDown", "getVolumeDown-EK5gGoQ", "VolumeMute", "getVolumeMute-EK5gGoQ", "VolumeUp", "getVolumeUp-EK5gGoQ", "W", "getW-EK5gGoQ", "WakeUp", "getWakeUp-EK5gGoQ", "Window", "getWindow-EK5gGoQ", "X", "getX-EK5gGoQ", "Y", "getY-EK5gGoQ", "Yen", "getYen-EK5gGoQ", "Z", "getZ-EK5gGoQ", "ZenkakuHankaru", "getZenkakuHankaru-EK5gGoQ", "Zero", "getZero-EK5gGoQ", "ZoomIn", "getZoomIn-EK5gGoQ", "ZoomOut", "getZoomOut-EK5gGoQ", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: getUnknown-EK5gGoQ, reason: not valid java name */
        public final long m4448getUnknownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Unknown;
        }

        /* JADX INFO: renamed from: getSoftLeft-EK5gGoQ, reason: not valid java name */
        public final long m4395getSoftLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SoftLeft;
        }

        /* JADX INFO: renamed from: getSoftRight-EK5gGoQ, reason: not valid java name */
        public final long m4396getSoftRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SoftRight;
        }

        /* JADX INFO: renamed from: getHome-EK5gGoQ, reason: not valid java name */
        public final long m4289getHomeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Home;
        }

        /* JADX INFO: renamed from: getBack-EK5gGoQ, reason: not valid java name */
        public final long m4189getBackEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Back;
        }

        /* JADX INFO: renamed from: getHelp-EK5gGoQ, reason: not valid java name */
        public final long m4287getHelpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Help;
        }

        /* JADX INFO: renamed from: getNavigatePrevious-EK5gGoQ, reason: not valid java name */
        public final long m4334getNavigatePreviousEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NavigatePrevious;
        }

        /* JADX INFO: renamed from: getNavigateNext-EK5gGoQ, reason: not valid java name */
        public final long m4332getNavigateNextEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NavigateNext;
        }

        /* JADX INFO: renamed from: getNavigateIn-EK5gGoQ, reason: not valid java name */
        public final long m4331getNavigateInEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NavigateIn;
        }

        /* JADX INFO: renamed from: getNavigateOut-EK5gGoQ, reason: not valid java name */
        public final long m4333getNavigateOutEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NavigateOut;
        }

        /* JADX INFO: renamed from: getSystemNavigationUp-EK5gGoQ, reason: not valid java name */
        public final long m4408getSystemNavigationUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SystemNavigationUp;
        }

        /* JADX INFO: renamed from: getSystemNavigationDown-EK5gGoQ, reason: not valid java name */
        public final long m4405getSystemNavigationDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SystemNavigationDown;
        }

        /* JADX INFO: renamed from: getSystemNavigationLeft-EK5gGoQ, reason: not valid java name */
        public final long m4406getSystemNavigationLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SystemNavigationLeft;
        }

        /* JADX INFO: renamed from: getSystemNavigationRight-EK5gGoQ, reason: not valid java name */
        public final long m4407getSystemNavigationRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SystemNavigationRight;
        }

        /* JADX INFO: renamed from: getCall-EK5gGoQ, reason: not valid java name */
        public final long m4231getCallEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Call;
        }

        /* JADX INFO: renamed from: getEndCall-EK5gGoQ, reason: not valid java name */
        public final long m4259getEndCallEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.EndCall;
        }

        /* JADX INFO: renamed from: getDirectionUp-EK5gGoQ, reason: not valid java name */
        public final long m4252getDirectionUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionUp;
        }

        /* JADX INFO: renamed from: getDirectionDown-EK5gGoQ, reason: not valid java name */
        public final long m4247getDirectionDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionDown;
        }

        /* JADX INFO: renamed from: getDirectionLeft-EK5gGoQ, reason: not valid java name */
        public final long m4250getDirectionLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionLeft;
        }

        /* JADX INFO: renamed from: getDirectionRight-EK5gGoQ, reason: not valid java name */
        public final long m4251getDirectionRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionRight;
        }

        /* JADX INFO: renamed from: getDirectionCenter-EK5gGoQ, reason: not valid java name */
        public final long m4246getDirectionCenterEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionCenter;
        }

        /* JADX INFO: renamed from: getDirectionUpLeft-EK5gGoQ, reason: not valid java name */
        public final long m4253getDirectionUpLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionUpLeft;
        }

        /* JADX INFO: renamed from: getDirectionDownLeft-EK5gGoQ, reason: not valid java name */
        public final long m4248getDirectionDownLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionDownLeft;
        }

        /* JADX INFO: renamed from: getDirectionUpRight-EK5gGoQ, reason: not valid java name */
        public final long m4254getDirectionUpRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionUpRight;
        }

        /* JADX INFO: renamed from: getDirectionDownRight-EK5gGoQ, reason: not valid java name */
        public final long m4249getDirectionDownRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.DirectionDownRight;
        }

        /* JADX INFO: renamed from: getVolumeUp-EK5gGoQ, reason: not valid java name */
        public final long m4453getVolumeUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.VolumeUp;
        }

        /* JADX INFO: renamed from: getVolumeDown-EK5gGoQ, reason: not valid java name */
        public final long m4451getVolumeDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.VolumeDown;
        }

        /* JADX INFO: renamed from: getPower-EK5gGoQ, reason: not valid java name */
        public final long m4370getPowerEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Power;
        }

        /* JADX INFO: renamed from: getCamera-EK5gGoQ, reason: not valid java name */
        public final long m4232getCameraEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Camera;
        }

        /* JADX INFO: renamed from: getClear-EK5gGoQ, reason: not valid java name */
        public final long m4237getClearEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Clear;
        }

        /* JADX INFO: renamed from: getZero-EK5gGoQ, reason: not valid java name */
        public final long m4462getZeroEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Zero;
        }

        /* JADX INFO: renamed from: getOne-EK5gGoQ, reason: not valid java name */
        public final long m4360getOneEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.One;
        }

        /* JADX INFO: renamed from: getTwo-EK5gGoQ, reason: not valid java name */
        public final long m4446getTwoEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Two;
        }

        /* JADX INFO: renamed from: getThree-EK5gGoQ, reason: not valid java name */
        public final long m4411getThreeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Three;
        }

        /* JADX INFO: renamed from: getFour-EK5gGoQ, reason: not valid java name */
        public final long m4280getFourEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Four;
        }

        /* JADX INFO: renamed from: getFive-EK5gGoQ, reason: not valid java name */
        public final long m4277getFiveEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Five;
        }

        /* JADX INFO: renamed from: getSix-EK5gGoQ, reason: not valid java name */
        public final long m4392getSixEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Six;
        }

        /* JADX INFO: renamed from: getSeven-EK5gGoQ, reason: not valid java name */
        public final long m4389getSevenEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Seven;
        }

        /* JADX INFO: renamed from: getEight-EK5gGoQ, reason: not valid java name */
        public final long m4257getEightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Eight;
        }

        /* JADX INFO: renamed from: getNine-EK5gGoQ, reason: not valid java name */
        public final long m4335getNineEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Nine;
        }

        /* JADX INFO: renamed from: getPlus-EK5gGoQ, reason: not valid java name */
        public final long m4368getPlusEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Plus;
        }

        /* JADX INFO: renamed from: getMinus-EK5gGoQ, reason: not valid java name */
        public final long m4324getMinusEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Minus;
        }

        /* JADX INFO: renamed from: getMultiply-EK5gGoQ, reason: not valid java name */
        public final long m4328getMultiplyEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Multiply;
        }

        /* JADX INFO: renamed from: getEquals-EK5gGoQ, reason: not valid java name */
        public final long m4262getEqualsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Equals;
        }

        /* JADX INFO: renamed from: getPound-EK5gGoQ, reason: not valid java name */
        public final long m4369getPoundEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Pound;
        }

        /* JADX INFO: renamed from: getA-EK5gGoQ, reason: not valid java name */
        public final long m4178getAEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.A;
        }

        /* JADX INFO: renamed from: getB-EK5gGoQ, reason: not valid java name */
        public final long m4188getBEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.B;
        }

        /* JADX INFO: renamed from: getC-EK5gGoQ, reason: not valid java name */
        public final long m4228getCEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.C;
        }

        /* JADX INFO: renamed from: getD-EK5gGoQ, reason: not valid java name */
        public final long m4244getDEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.D;
        }

        /* JADX INFO: renamed from: getE-EK5gGoQ, reason: not valid java name */
        public final long m4256getEEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.E;
        }

        /* JADX INFO: renamed from: getF-EK5gGoQ, reason: not valid java name */
        public final long m4264getFEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F;
        }

        /* JADX INFO: renamed from: getG-EK5gGoQ, reason: not valid java name */
        public final long m4282getGEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.G;
        }

        /* JADX INFO: renamed from: getH-EK5gGoQ, reason: not valid java name */
        public final long m4285getHEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.H;
        }

        /* JADX INFO: renamed from: getI-EK5gGoQ, reason: not valid java name */
        public final long m4290getIEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.I;
        }

        /* JADX INFO: renamed from: getJ-EK5gGoQ, reason: not valid java name */
        public final long m4293getJEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.J;
        }

        /* JADX INFO: renamed from: getK-EK5gGoQ, reason: not valid java name */
        public final long m4294getKEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.K;
        }

        /* JADX INFO: renamed from: getL-EK5gGoQ, reason: not valid java name */
        public final long m4297getLEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.L;
        }

        /* JADX INFO: renamed from: getM-EK5gGoQ, reason: not valid java name */
        public final long m4301getMEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.M;
        }

        /* JADX INFO: renamed from: getN-EK5gGoQ, reason: not valid java name */
        public final long m4330getNEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.N;
        }

        /* JADX INFO: renamed from: getO-EK5gGoQ, reason: not valid java name */
        public final long m4359getOEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.O;
        }

        /* JADX INFO: renamed from: getP-EK5gGoQ, reason: not valid java name */
        public final long m4361getPEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.P;
        }

        /* JADX INFO: renamed from: getQ-EK5gGoQ, reason: not valid java name */
        public final long m4377getQEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Q;
        }

        /* JADX INFO: renamed from: getR-EK5gGoQ, reason: not valid java name */
        public final long m4378getREK5gGoQ() {
            return androidx.compose.ui.input.key.Key.R;
        }

        /* JADX INFO: renamed from: getS-EK5gGoQ, reason: not valid java name */
        public final long m4382getSEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.S;
        }

        /* JADX INFO: renamed from: getT-EK5gGoQ, reason: not valid java name */
        public final long m4409getTEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.T;
        }

        /* JADX INFO: renamed from: getU-EK5gGoQ, reason: not valid java name */
        public final long m4447getUEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.U;
        }

        /* JADX INFO: renamed from: getV-EK5gGoQ, reason: not valid java name */
        public final long m4449getVEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.V;
        }

        /* JADX INFO: renamed from: getW-EK5gGoQ, reason: not valid java name */
        public final long m4454getWEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.W;
        }

        /* JADX INFO: renamed from: getX-EK5gGoQ, reason: not valid java name */
        public final long m4457getXEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.X;
        }

        /* JADX INFO: renamed from: getY-EK5gGoQ, reason: not valid java name */
        public final long m4458getYEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Y;
        }

        /* JADX INFO: renamed from: getZ-EK5gGoQ, reason: not valid java name */
        public final long m4460getZEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Z;
        }

        /* JADX INFO: renamed from: getComma-EK5gGoQ, reason: not valid java name */
        public final long m4238getCommaEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Comma;
        }

        /* JADX INFO: renamed from: getPeriod-EK5gGoQ, reason: not valid java name */
        public final long m4366getPeriodEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Period;
        }

        /* JADX INFO: renamed from: getAltLeft-EK5gGoQ, reason: not valid java name */
        public final long m4180getAltLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AltLeft;
        }

        /* JADX INFO: renamed from: getAltRight-EK5gGoQ, reason: not valid java name */
        public final long m4181getAltRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AltRight;
        }

        /* JADX INFO: renamed from: getShiftLeft-EK5gGoQ, reason: not valid java name */
        public final long m4390getShiftLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ShiftLeft;
        }

        /* JADX INFO: renamed from: getShiftRight-EK5gGoQ, reason: not valid java name */
        public final long m4391getShiftRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ShiftRight;
        }

        /* JADX INFO: renamed from: getTab-EK5gGoQ, reason: not valid java name */
        public final long m4410getTabEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Tab;
        }

        /* JADX INFO: renamed from: getSpacebar-EK5gGoQ, reason: not valid java name */
        public final long m4398getSpacebarEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Spacebar;
        }

        /* JADX INFO: renamed from: getSymbol-EK5gGoQ, reason: not valid java name */
        public final long m4404getSymbolEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Symbol;
        }

        /* JADX INFO: renamed from: getBrowser-EK5gGoQ, reason: not valid java name */
        public final long m4196getBrowserEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Browser;
        }

        /* JADX INFO: renamed from: getEnvelope-EK5gGoQ, reason: not valid java name */
        public final long m4261getEnvelopeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Envelope;
        }

        /* JADX INFO: renamed from: getEnter-EK5gGoQ, reason: not valid java name */
        public final long m4260getEnterEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Enter;
        }

        /* JADX INFO: renamed from: getBackspace-EK5gGoQ, reason: not valid java name */
        public final long m4191getBackspaceEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Backspace;
        }

        /* JADX INFO: renamed from: getDelete-EK5gGoQ, reason: not valid java name */
        public final long m4245getDeleteEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Delete;
        }

        /* JADX INFO: renamed from: getEscape-EK5gGoQ, reason: not valid java name */
        public final long m4263getEscapeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Escape;
        }

        /* JADX INFO: renamed from: getCtrlLeft-EK5gGoQ, reason: not valid java name */
        public final long m4241getCtrlLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.CtrlLeft;
        }

        /* JADX INFO: renamed from: getCtrlRight-EK5gGoQ, reason: not valid java name */
        public final long m4242getCtrlRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.CtrlRight;
        }

        /* JADX INFO: renamed from: getCapsLock-EK5gGoQ, reason: not valid java name */
        public final long m4233getCapsLockEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.CapsLock;
        }

        /* JADX INFO: renamed from: getScrollLock-EK5gGoQ, reason: not valid java name */
        public final long m4383getScrollLockEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ScrollLock;
        }

        /* JADX INFO: renamed from: getMetaLeft-EK5gGoQ, reason: not valid java name */
        public final long m4321getMetaLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MetaLeft;
        }

        /* JADX INFO: renamed from: getMetaRight-EK5gGoQ, reason: not valid java name */
        public final long m4322getMetaRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MetaRight;
        }

        /* JADX INFO: renamed from: getFunction-EK5gGoQ, reason: not valid java name */
        public final long m4281getFunctionEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Function;
        }

        /* JADX INFO: renamed from: getPrintScreen-EK5gGoQ, reason: not valid java name */
        public final long m4371getPrintScreenEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.PrintScreen;
        }

        /* JADX INFO: renamed from: getBreak-EK5gGoQ, reason: not valid java name */
        public final long m4193getBreakEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Break;
        }

        /* JADX INFO: renamed from: getMoveHome-EK5gGoQ, reason: not valid java name */
        public final long m4326getMoveHomeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MoveHome;
        }

        /* JADX INFO: renamed from: getMoveEnd-EK5gGoQ, reason: not valid java name */
        public final long m4325getMoveEndEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MoveEnd;
        }

        /* JADX INFO: renamed from: getInsert-EK5gGoQ, reason: not valid java name */
        public final long m4292getInsertEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Insert;
        }

        /* JADX INFO: renamed from: getCut-EK5gGoQ, reason: not valid java name */
        public final long m4243getCutEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Cut;
        }

        /* JADX INFO: renamed from: getCopy-EK5gGoQ, reason: not valid java name */
        public final long m4240getCopyEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Copy;
        }

        /* JADX INFO: renamed from: getPaste-EK5gGoQ, reason: not valid java name */
        public final long m4365getPasteEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Paste;
        }

        /* JADX INFO: renamed from: getGrave-EK5gGoQ, reason: not valid java name */
        public final long m4283getGraveEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Grave;
        }

        /* JADX INFO: renamed from: getLeftBracket-EK5gGoQ, reason: not valid java name */
        public final long m4300getLeftBracketEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.LeftBracket;
        }

        /* JADX INFO: renamed from: getRightBracket-EK5gGoQ, reason: not valid java name */
        public final long m4380getRightBracketEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.RightBracket;
        }

        /* JADX INFO: renamed from: getSlash-EK5gGoQ, reason: not valid java name */
        public final long m4393getSlashEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Slash;
        }

        /* JADX INFO: renamed from: getBackslash-EK5gGoQ, reason: not valid java name */
        public final long m4190getBackslashEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Backslash;
        }

        /* JADX INFO: renamed from: getSemicolon-EK5gGoQ, reason: not valid java name */
        public final long m4385getSemicolonEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Semicolon;
        }

        /* JADX INFO: renamed from: getApostrophe-EK5gGoQ, reason: not valid java name */
        public final long m4182getApostropheEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Apostrophe;
        }

        /* JADX INFO: renamed from: getAt-EK5gGoQ, reason: not valid java name */
        public final long m4185getAtEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.At;
        }

        /* JADX INFO: renamed from: getNumber-EK5gGoQ, reason: not valid java name */
        public final long m4358getNumberEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Number;
        }

        /* JADX INFO: renamed from: getHeadsetHook-EK5gGoQ, reason: not valid java name */
        public final long m4286getHeadsetHookEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.HeadsetHook;
        }

        /* JADX INFO: renamed from: getFocus-EK5gGoQ, reason: not valid java name */
        public final long m4278getFocusEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Focus;
        }

        /* JADX INFO: renamed from: getMenu-EK5gGoQ, reason: not valid java name */
        public final long m4320getMenuEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Menu;
        }

        /* JADX INFO: renamed from: getNotification-EK5gGoQ, reason: not valid java name */
        public final long m4336getNotificationEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Notification;
        }

        /* JADX INFO: renamed from: getSearch-EK5gGoQ, reason: not valid java name */
        public final long m4384getSearchEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Search;
        }

        /* JADX INFO: renamed from: getPageUp-EK5gGoQ, reason: not valid java name */
        public final long m4363getPageUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.PageUp;
        }

        /* JADX INFO: renamed from: getPageDown-EK5gGoQ, reason: not valid java name */
        public final long m4362getPageDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.PageDown;
        }

        /* JADX INFO: renamed from: getPictureSymbols-EK5gGoQ, reason: not valid java name */
        public final long m4367getPictureSymbolsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.PictureSymbols;
        }

        /* JADX INFO: renamed from: getSwitchCharset-EK5gGoQ, reason: not valid java name */
        public final long m4403getSwitchCharsetEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SwitchCharset;
        }

        /* JADX INFO: renamed from: getButtonA-EK5gGoQ, reason: not valid java name */
        public final long m4213getButtonAEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonA;
        }

        /* JADX INFO: renamed from: getButtonB-EK5gGoQ, reason: not valid java name */
        public final long m4214getButtonBEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonB;
        }

        /* JADX INFO: renamed from: getButtonC-EK5gGoQ, reason: not valid java name */
        public final long m4215getButtonCEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonC;
        }

        /* JADX INFO: renamed from: getButtonX-EK5gGoQ, reason: not valid java name */
        public final long m4225getButtonXEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonX;
        }

        /* JADX INFO: renamed from: getButtonY-EK5gGoQ, reason: not valid java name */
        public final long m4226getButtonYEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonY;
        }

        /* JADX INFO: renamed from: getButtonZ-EK5gGoQ, reason: not valid java name */
        public final long m4227getButtonZEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonZ;
        }

        /* JADX INFO: renamed from: getButtonL1-EK5gGoQ, reason: not valid java name */
        public final long m4216getButtonL1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonL1;
        }

        /* JADX INFO: renamed from: getButtonR1-EK5gGoQ, reason: not valid java name */
        public final long m4219getButtonR1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonR1;
        }

        /* JADX INFO: renamed from: getButtonL2-EK5gGoQ, reason: not valid java name */
        public final long m4217getButtonL2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonL2;
        }

        /* JADX INFO: renamed from: getButtonR2-EK5gGoQ, reason: not valid java name */
        public final long m4220getButtonR2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonR2;
        }

        /* JADX INFO: renamed from: getButtonThumbLeft-EK5gGoQ, reason: not valid java name */
        public final long m4223getButtonThumbLeftEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonThumbLeft;
        }

        /* JADX INFO: renamed from: getButtonThumbRight-EK5gGoQ, reason: not valid java name */
        public final long m4224getButtonThumbRightEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonThumbRight;
        }

        /* JADX INFO: renamed from: getButtonStart-EK5gGoQ, reason: not valid java name */
        public final long m4222getButtonStartEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonStart;
        }

        /* JADX INFO: renamed from: getButtonSelect-EK5gGoQ, reason: not valid java name */
        public final long m4221getButtonSelectEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonSelect;
        }

        /* JADX INFO: renamed from: getButtonMode-EK5gGoQ, reason: not valid java name */
        public final long m4218getButtonModeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ButtonMode;
        }

        /* JADX INFO: renamed from: getButton1-EK5gGoQ, reason: not valid java name */
        public final long m4197getButton1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button1;
        }

        /* JADX INFO: renamed from: getButton2-EK5gGoQ, reason: not valid java name */
        public final long m4205getButton2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button2;
        }

        /* JADX INFO: renamed from: getButton3-EK5gGoQ, reason: not valid java name */
        public final long m4206getButton3EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button3;
        }

        /* JADX INFO: renamed from: getButton4-EK5gGoQ, reason: not valid java name */
        public final long m4207getButton4EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button4;
        }

        /* JADX INFO: renamed from: getButton5-EK5gGoQ, reason: not valid java name */
        public final long m4208getButton5EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button5;
        }

        /* JADX INFO: renamed from: getButton6-EK5gGoQ, reason: not valid java name */
        public final long m4209getButton6EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button6;
        }

        /* JADX INFO: renamed from: getButton7-EK5gGoQ, reason: not valid java name */
        public final long m4210getButton7EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button7;
        }

        /* JADX INFO: renamed from: getButton8-EK5gGoQ, reason: not valid java name */
        public final long m4211getButton8EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button8;
        }

        /* JADX INFO: renamed from: getButton9-EK5gGoQ, reason: not valid java name */
        public final long m4212getButton9EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button9;
        }

        /* JADX INFO: renamed from: getButton10-EK5gGoQ, reason: not valid java name */
        public final long m4198getButton10EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button10;
        }

        /* JADX INFO: renamed from: getButton11-EK5gGoQ, reason: not valid java name */
        public final long m4199getButton11EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button11;
        }

        /* JADX INFO: renamed from: getButton12-EK5gGoQ, reason: not valid java name */
        public final long m4200getButton12EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button12;
        }

        /* JADX INFO: renamed from: getButton13-EK5gGoQ, reason: not valid java name */
        public final long m4201getButton13EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button13;
        }

        /* JADX INFO: renamed from: getButton14-EK5gGoQ, reason: not valid java name */
        public final long m4202getButton14EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button14;
        }

        /* JADX INFO: renamed from: getButton15-EK5gGoQ, reason: not valid java name */
        public final long m4203getButton15EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button15;
        }

        /* JADX INFO: renamed from: getButton16-EK5gGoQ, reason: not valid java name */
        public final long m4204getButton16EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Button16;
        }

        /* JADX INFO: renamed from: getForward-EK5gGoQ, reason: not valid java name */
        public final long m4279getForwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Forward;
        }

        /* JADX INFO: renamed from: getF1-EK5gGoQ, reason: not valid java name */
        public final long m4265getF1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F1;
        }

        /* JADX INFO: renamed from: getF2-EK5gGoQ, reason: not valid java name */
        public final long m4269getF2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F2;
        }

        /* JADX INFO: renamed from: getF3-EK5gGoQ, reason: not valid java name */
        public final long m4270getF3EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F3;
        }

        /* JADX INFO: renamed from: getF4-EK5gGoQ, reason: not valid java name */
        public final long m4271getF4EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F4;
        }

        /* JADX INFO: renamed from: getF5-EK5gGoQ, reason: not valid java name */
        public final long m4272getF5EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F5;
        }

        /* JADX INFO: renamed from: getF6-EK5gGoQ, reason: not valid java name */
        public final long m4273getF6EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F6;
        }

        /* JADX INFO: renamed from: getF7-EK5gGoQ, reason: not valid java name */
        public final long m4274getF7EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F7;
        }

        /* JADX INFO: renamed from: getF8-EK5gGoQ, reason: not valid java name */
        public final long m4275getF8EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F8;
        }

        /* JADX INFO: renamed from: getF9-EK5gGoQ, reason: not valid java name */
        public final long m4276getF9EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F9;
        }

        /* JADX INFO: renamed from: getF10-EK5gGoQ, reason: not valid java name */
        public final long m4266getF10EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F10;
        }

        /* JADX INFO: renamed from: getF11-EK5gGoQ, reason: not valid java name */
        public final long m4267getF11EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F11;
        }

        /* JADX INFO: renamed from: getF12-EK5gGoQ, reason: not valid java name */
        public final long m4268getF12EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.F12;
        }

        /* JADX INFO: renamed from: getNumLock-EK5gGoQ, reason: not valid java name */
        public final long m4337getNumLockEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumLock;
        }

        /* JADX INFO: renamed from: getNumPad0-EK5gGoQ, reason: not valid java name */
        public final long m4338getNumPad0EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad0;
        }

        /* JADX INFO: renamed from: getNumPad1-EK5gGoQ, reason: not valid java name */
        public final long m4339getNumPad1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad1;
        }

        /* JADX INFO: renamed from: getNumPad2-EK5gGoQ, reason: not valid java name */
        public final long m4340getNumPad2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad2;
        }

        /* JADX INFO: renamed from: getNumPad3-EK5gGoQ, reason: not valid java name */
        public final long m4341getNumPad3EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad3;
        }

        /* JADX INFO: renamed from: getNumPad4-EK5gGoQ, reason: not valid java name */
        public final long m4342getNumPad4EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad4;
        }

        /* JADX INFO: renamed from: getNumPad5-EK5gGoQ, reason: not valid java name */
        public final long m4343getNumPad5EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad5;
        }

        /* JADX INFO: renamed from: getNumPad6-EK5gGoQ, reason: not valid java name */
        public final long m4344getNumPad6EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad6;
        }

        /* JADX INFO: renamed from: getNumPad7-EK5gGoQ, reason: not valid java name */
        public final long m4345getNumPad7EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad7;
        }

        /* JADX INFO: renamed from: getNumPad8-EK5gGoQ, reason: not valid java name */
        public final long m4346getNumPad8EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad8;
        }

        /* JADX INFO: renamed from: getNumPad9-EK5gGoQ, reason: not valid java name */
        public final long m4347getNumPad9EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPad9;
        }

        /* JADX INFO: renamed from: getNumPadDivide-EK5gGoQ, reason: not valid java name */
        public final long m4350getNumPadDivideEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadDivide;
        }

        /* JADX INFO: renamed from: getNumPadMultiply-EK5gGoQ, reason: not valid java name */
        public final long m4355getNumPadMultiplyEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadMultiply;
        }

        /* JADX INFO: renamed from: getNumPadSubtract-EK5gGoQ, reason: not valid java name */
        public final long m4357getNumPadSubtractEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadSubtract;
        }

        /* JADX INFO: renamed from: getNumPadAdd-EK5gGoQ, reason: not valid java name */
        public final long m4348getNumPadAddEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadAdd;
        }

        /* JADX INFO: renamed from: getNumPadDot-EK5gGoQ, reason: not valid java name */
        public final long m4351getNumPadDotEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadDot;
        }

        /* JADX INFO: renamed from: getNumPadComma-EK5gGoQ, reason: not valid java name */
        public final long m4349getNumPadCommaEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadComma;
        }

        /* JADX INFO: renamed from: getNumPadEnter-EK5gGoQ, reason: not valid java name */
        public final long m4352getNumPadEnterEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadEnter;
        }

        /* JADX INFO: renamed from: getNumPadEquals-EK5gGoQ, reason: not valid java name */
        public final long m4353getNumPadEqualsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadEquals;
        }

        /* JADX INFO: renamed from: getNumPadLeftParenthesis-EK5gGoQ, reason: not valid java name */
        public final long m4354getNumPadLeftParenthesisEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadLeftParenthesis;
        }

        /* JADX INFO: renamed from: getNumPadRightParenthesis-EK5gGoQ, reason: not valid java name */
        public final long m4356getNumPadRightParenthesisEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.NumPadRightParenthesis;
        }

        /* JADX INFO: renamed from: getMediaPlay-EK5gGoQ, reason: not valid java name */
        public final long m4309getMediaPlayEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaPlay;
        }

        /* JADX INFO: renamed from: getMediaPause-EK5gGoQ, reason: not valid java name */
        public final long m4308getMediaPauseEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaPause;
        }

        /* JADX INFO: renamed from: getMediaPlayPause-EK5gGoQ, reason: not valid java name */
        public final long m4310getMediaPlayPauseEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaPlayPause;
        }

        /* JADX INFO: renamed from: getMediaStop-EK5gGoQ, reason: not valid java name */
        public final long m4318getMediaStopEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaStop;
        }

        /* JADX INFO: renamed from: getMediaRecord-EK5gGoQ, reason: not valid java name */
        public final long m4312getMediaRecordEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaRecord;
        }

        /* JADX INFO: renamed from: getMediaNext-EK5gGoQ, reason: not valid java name */
        public final long m4307getMediaNextEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaNext;
        }

        /* JADX INFO: renamed from: getMediaPrevious-EK5gGoQ, reason: not valid java name */
        public final long m4311getMediaPreviousEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaPrevious;
        }

        /* JADX INFO: renamed from: getMediaRewind-EK5gGoQ, reason: not valid java name */
        public final long m4313getMediaRewindEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaRewind;
        }

        /* JADX INFO: renamed from: getMediaFastForward-EK5gGoQ, reason: not valid java name */
        public final long m4306getMediaFastForwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaFastForward;
        }

        /* JADX INFO: renamed from: getMediaClose-EK5gGoQ, reason: not valid java name */
        public final long m4304getMediaCloseEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaClose;
        }

        /* JADX INFO: renamed from: getMediaAudioTrack-EK5gGoQ, reason: not valid java name */
        public final long m4303getMediaAudioTrackEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaAudioTrack;
        }

        /* JADX INFO: renamed from: getMediaEject-EK5gGoQ, reason: not valid java name */
        public final long m4305getMediaEjectEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaEject;
        }

        /* JADX INFO: renamed from: getMediaTopMenu-EK5gGoQ, reason: not valid java name */
        public final long m4319getMediaTopMenuEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaTopMenu;
        }

        /* JADX INFO: renamed from: getMediaSkipForward-EK5gGoQ, reason: not valid java name */
        public final long m4315getMediaSkipForwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaSkipForward;
        }

        /* JADX INFO: renamed from: getMediaSkipBackward-EK5gGoQ, reason: not valid java name */
        public final long m4314getMediaSkipBackwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaSkipBackward;
        }

        /* JADX INFO: renamed from: getMediaStepForward-EK5gGoQ, reason: not valid java name */
        public final long m4317getMediaStepForwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaStepForward;
        }

        /* JADX INFO: renamed from: getMediaStepBackward-EK5gGoQ, reason: not valid java name */
        public final long m4316getMediaStepBackwardEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MediaStepBackward;
        }

        /* JADX INFO: renamed from: getMicrophoneMute-EK5gGoQ, reason: not valid java name */
        public final long m4323getMicrophoneMuteEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MicrophoneMute;
        }

        /* JADX INFO: renamed from: getVolumeMute-EK5gGoQ, reason: not valid java name */
        public final long m4452getVolumeMuteEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.VolumeMute;
        }

        /* JADX INFO: renamed from: getInfo-EK5gGoQ, reason: not valid java name */
        public final long m4291getInfoEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Info;
        }

        /* JADX INFO: renamed from: getChannelUp-EK5gGoQ, reason: not valid java name */
        public final long m4236getChannelUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ChannelUp;
        }

        /* JADX INFO: renamed from: getChannelDown-EK5gGoQ, reason: not valid java name */
        public final long m4235getChannelDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ChannelDown;
        }

        /* JADX INFO: renamed from: getZoomIn-EK5gGoQ, reason: not valid java name */
        public final long m4463getZoomInEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ZoomIn;
        }

        /* JADX INFO: renamed from: getZoomOut-EK5gGoQ, reason: not valid java name */
        public final long m4464getZoomOutEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ZoomOut;
        }

        /* JADX INFO: renamed from: getTv-EK5gGoQ, reason: not valid java name */
        public final long m4415getTvEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Tv;
        }

        /* JADX INFO: renamed from: getWindow-EK5gGoQ, reason: not valid java name */
        public final long m4456getWindowEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Window;
        }

        /* JADX INFO: renamed from: getGuide-EK5gGoQ, reason: not valid java name */
        public final long m4284getGuideEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Guide;
        }

        /* JADX INFO: renamed from: getDvr-EK5gGoQ, reason: not valid java name */
        public final long m4255getDvrEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Dvr;
        }

        /* JADX INFO: renamed from: getBookmark-EK5gGoQ, reason: not valid java name */
        public final long m4192getBookmarkEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Bookmark;
        }

        /* JADX INFO: renamed from: getCaptions-EK5gGoQ, reason: not valid java name */
        public final long m4234getCaptionsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Captions;
        }

        /* JADX INFO: renamed from: getSettings-EK5gGoQ, reason: not valid java name */
        public final long m4388getSettingsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Settings;
        }

        /* JADX INFO: renamed from: getTvPower-EK5gGoQ, reason: not valid java name */
        public final long m4435getTvPowerEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvPower;
        }

        /* JADX INFO: renamed from: getTvInput-EK5gGoQ, reason: not valid java name */
        public final long m4422getTvInputEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInput;
        }

        /* JADX INFO: renamed from: getSetTopBoxPower-EK5gGoQ, reason: not valid java name */
        public final long m4387getSetTopBoxPowerEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SetTopBoxPower;
        }

        /* JADX INFO: renamed from: getSetTopBoxInput-EK5gGoQ, reason: not valid java name */
        public final long m4386getSetTopBoxInputEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SetTopBoxInput;
        }

        /* JADX INFO: renamed from: getAvReceiverPower-EK5gGoQ, reason: not valid java name */
        public final long m4187getAvReceiverPowerEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AvReceiverPower;
        }

        /* JADX INFO: renamed from: getAvReceiverInput-EK5gGoQ, reason: not valid java name */
        public final long m4186getAvReceiverInputEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AvReceiverInput;
        }

        /* JADX INFO: renamed from: getProgramRed-EK5gGoQ, reason: not valid java name */
        public final long m4375getProgramRedEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ProgramRed;
        }

        /* JADX INFO: renamed from: getProgramGreen-EK5gGoQ, reason: not valid java name */
        public final long m4374getProgramGreenEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ProgramGreen;
        }

        /* JADX INFO: renamed from: getProgramYellow-EK5gGoQ, reason: not valid java name */
        public final long m4376getProgramYellowEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ProgramYellow;
        }

        /* JADX INFO: renamed from: getProgramBlue-EK5gGoQ, reason: not valid java name */
        public final long m4373getProgramBlueEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ProgramBlue;
        }

        /* JADX INFO: renamed from: getAppSwitch-EK5gGoQ, reason: not valid java name */
        public final long m4183getAppSwitchEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AppSwitch;
        }

        /* JADX INFO: renamed from: getLanguageSwitch-EK5gGoQ, reason: not valid java name */
        public final long m4298getLanguageSwitchEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.LanguageSwitch;
        }

        /* JADX INFO: renamed from: getMannerMode-EK5gGoQ, reason: not valid java name */
        public final long m4302getMannerModeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.MannerMode;
        }

        /* JADX INFO: renamed from: getToggle2D3D-EK5gGoQ, reason: not valid java name */
        public final long m4414getToggle2D3DEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Toggle2D3D;
        }

        /* JADX INFO: renamed from: getContacts-EK5gGoQ, reason: not valid java name */
        public final long m4239getContactsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Contacts;
        }

        /* JADX INFO: renamed from: getCalendar-EK5gGoQ, reason: not valid java name */
        public final long m4230getCalendarEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Calendar;
        }

        /* JADX INFO: renamed from: getMusic-EK5gGoQ, reason: not valid java name */
        public final long m4329getMusicEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Music;
        }

        /* JADX INFO: renamed from: getCalculator-EK5gGoQ, reason: not valid java name */
        public final long m4229getCalculatorEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Calculator;
        }

        /* JADX INFO: renamed from: getZenkakuHankaru-EK5gGoQ, reason: not valid java name */
        public final long m4461getZenkakuHankaruEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ZenkakuHankaru;
        }

        /* JADX INFO: renamed from: getEisu-EK5gGoQ, reason: not valid java name */
        public final long m4258getEisuEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Eisu;
        }

        /* JADX INFO: renamed from: getMuhenkan-EK5gGoQ, reason: not valid java name */
        public final long m4327getMuhenkanEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Muhenkan;
        }

        /* JADX INFO: renamed from: getHenkan-EK5gGoQ, reason: not valid java name */
        public final long m4288getHenkanEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Henkan;
        }

        /* JADX INFO: renamed from: getKatakanaHiragana-EK5gGoQ, reason: not valid java name */
        public final long m4296getKatakanaHiraganaEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.KatakanaHiragana;
        }

        /* JADX INFO: renamed from: getYen-EK5gGoQ, reason: not valid java name */
        public final long m4459getYenEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Yen;
        }

        /* JADX INFO: renamed from: getRo-EK5gGoQ, reason: not valid java name */
        public final long m4381getRoEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Ro;
        }

        /* JADX INFO: renamed from: getKana-EK5gGoQ, reason: not valid java name */
        public final long m4295getKanaEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Kana;
        }

        /* JADX INFO: renamed from: getAssist-EK5gGoQ, reason: not valid java name */
        public final long m4184getAssistEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Assist;
        }

        /* JADX INFO: renamed from: getBrightnessDown-EK5gGoQ, reason: not valid java name */
        public final long m4194getBrightnessDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.BrightnessDown;
        }

        /* JADX INFO: renamed from: getBrightnessUp-EK5gGoQ, reason: not valid java name */
        public final long m4195getBrightnessUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.BrightnessUp;
        }

        /* JADX INFO: renamed from: getSleep-EK5gGoQ, reason: not valid java name */
        public final long m4394getSleepEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Sleep;
        }

        /* JADX INFO: renamed from: getWakeUp-EK5gGoQ, reason: not valid java name */
        public final long m4455getWakeUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.WakeUp;
        }

        /* JADX INFO: renamed from: getSoftSleep-EK5gGoQ, reason: not valid java name */
        public final long m4397getSoftSleepEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.SoftSleep;
        }

        /* JADX INFO: renamed from: getPairing-EK5gGoQ, reason: not valid java name */
        public final long m4364getPairingEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Pairing;
        }

        /* JADX INFO: renamed from: getLastChannel-EK5gGoQ, reason: not valid java name */
        public final long m4299getLastChannelEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.LastChannel;
        }

        /* JADX INFO: renamed from: getTvDataService-EK5gGoQ, reason: not valid java name */
        public final long m4421getTvDataServiceEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvDataService;
        }

        /* JADX INFO: renamed from: getVoiceAssist-EK5gGoQ, reason: not valid java name */
        public final long m4450getVoiceAssistEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.VoiceAssist;
        }

        /* JADX INFO: renamed from: getTvRadioService-EK5gGoQ, reason: not valid java name */
        public final long m4436getTvRadioServiceEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvRadioService;
        }

        /* JADX INFO: renamed from: getTvTeletext-EK5gGoQ, reason: not valid java name */
        public final long m4441getTvTeletextEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvTeletext;
        }

        /* JADX INFO: renamed from: getTvNumberEntry-EK5gGoQ, reason: not valid java name */
        public final long m4434getTvNumberEntryEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvNumberEntry;
        }

        /* JADX INFO: renamed from: getTvTerrestrialAnalog-EK5gGoQ, reason: not valid java name */
        public final long m4442getTvTerrestrialAnalogEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvTerrestrialAnalog;
        }

        /* JADX INFO: renamed from: getTvTerrestrialDigital-EK5gGoQ, reason: not valid java name */
        public final long m4443getTvTerrestrialDigitalEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvTerrestrialDigital;
        }

        /* JADX INFO: renamed from: getTvSatellite-EK5gGoQ, reason: not valid java name */
        public final long m4437getTvSatelliteEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvSatellite;
        }

        /* JADX INFO: renamed from: getTvSatelliteBs-EK5gGoQ, reason: not valid java name */
        public final long m4438getTvSatelliteBsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvSatelliteBs;
        }

        /* JADX INFO: renamed from: getTvSatelliteCs-EK5gGoQ, reason: not valid java name */
        public final long m4439getTvSatelliteCsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvSatelliteCs;
        }

        /* JADX INFO: renamed from: getTvSatelliteService-EK5gGoQ, reason: not valid java name */
        public final long m4440getTvSatelliteServiceEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvSatelliteService;
        }

        /* JADX INFO: renamed from: getTvNetwork-EK5gGoQ, reason: not valid java name */
        public final long m4433getTvNetworkEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvNetwork;
        }

        /* JADX INFO: renamed from: getTvAntennaCable-EK5gGoQ, reason: not valid java name */
        public final long m4416getTvAntennaCableEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvAntennaCable;
        }

        /* JADX INFO: renamed from: getTvInputHdmi1-EK5gGoQ, reason: not valid java name */
        public final long m4427getTvInputHdmi1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputHdmi1;
        }

        /* JADX INFO: renamed from: getTvInputHdmi2-EK5gGoQ, reason: not valid java name */
        public final long m4428getTvInputHdmi2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputHdmi2;
        }

        /* JADX INFO: renamed from: getTvInputHdmi3-EK5gGoQ, reason: not valid java name */
        public final long m4429getTvInputHdmi3EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputHdmi3;
        }

        /* JADX INFO: renamed from: getTvInputHdmi4-EK5gGoQ, reason: not valid java name */
        public final long m4430getTvInputHdmi4EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputHdmi4;
        }

        /* JADX INFO: renamed from: getTvInputComposite1-EK5gGoQ, reason: not valid java name */
        public final long m4425getTvInputComposite1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputComposite1;
        }

        /* JADX INFO: renamed from: getTvInputComposite2-EK5gGoQ, reason: not valid java name */
        public final long m4426getTvInputComposite2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputComposite2;
        }

        /* JADX INFO: renamed from: getTvInputComponent1-EK5gGoQ, reason: not valid java name */
        public final long m4423getTvInputComponent1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputComponent1;
        }

        /* JADX INFO: renamed from: getTvInputComponent2-EK5gGoQ, reason: not valid java name */
        public final long m4424getTvInputComponent2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputComponent2;
        }

        /* JADX INFO: renamed from: getTvInputVga1-EK5gGoQ, reason: not valid java name */
        public final long m4431getTvInputVga1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvInputVga1;
        }

        /* JADX INFO: renamed from: getTvAudioDescription-EK5gGoQ, reason: not valid java name */
        public final long m4417getTvAudioDescriptionEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvAudioDescription;
        }

        /* JADX INFO: renamed from: getTvAudioDescriptionMixingVolumeUp-EK5gGoQ, reason: not valid java name */
        public final long m4419getTvAudioDescriptionMixingVolumeUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvAudioDescriptionMixingVolumeUp;
        }

        /* JADX INFO: renamed from: getTvAudioDescriptionMixingVolumeDown-EK5gGoQ, reason: not valid java name */
        public final long m4418getTvAudioDescriptionMixingVolumeDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvAudioDescriptionMixingVolumeDown;
        }

        /* JADX INFO: renamed from: getTvZoomMode-EK5gGoQ, reason: not valid java name */
        public final long m4445getTvZoomModeEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvZoomMode;
        }

        /* JADX INFO: renamed from: getTvContentsMenu-EK5gGoQ, reason: not valid java name */
        public final long m4420getTvContentsMenuEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvContentsMenu;
        }

        /* JADX INFO: renamed from: getTvMediaContextMenu-EK5gGoQ, reason: not valid java name */
        public final long m4432getTvMediaContextMenuEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvMediaContextMenu;
        }

        /* JADX INFO: renamed from: getTvTimerProgramming-EK5gGoQ, reason: not valid java name */
        public final long m4444getTvTimerProgrammingEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.TvTimerProgramming;
        }

        /* JADX INFO: renamed from: getStemPrimary-EK5gGoQ, reason: not valid java name */
        public final long m4402getStemPrimaryEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.StemPrimary;
        }

        /* JADX INFO: renamed from: getStem1-EK5gGoQ, reason: not valid java name */
        public final long m4399getStem1EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Stem1;
        }

        /* JADX INFO: renamed from: getStem2-EK5gGoQ, reason: not valid java name */
        public final long m4400getStem2EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Stem2;
        }

        /* JADX INFO: renamed from: getStem3-EK5gGoQ, reason: not valid java name */
        public final long m4401getStem3EK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Stem3;
        }

        /* JADX INFO: renamed from: getAllApps-EK5gGoQ, reason: not valid java name */
        public final long m4179getAllAppsEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.AllApps;
        }

        /* JADX INFO: renamed from: getRefresh-EK5gGoQ, reason: not valid java name */
        public final long m4379getRefreshEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.Refresh;
        }

        /* JADX INFO: renamed from: getThumbsUp-EK5gGoQ, reason: not valid java name */
        public final long m4413getThumbsUpEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ThumbsUp;
        }

        /* JADX INFO: renamed from: getThumbsDown-EK5gGoQ, reason: not valid java name */
        public final long m4412getThumbsDownEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ThumbsDown;
        }

        /* JADX INFO: renamed from: getProfileSwitch-EK5gGoQ, reason: not valid java name */
        public final long m4372getProfileSwitchEK5gGoQ() {
            return androidx.compose.ui.input.key.Key.ProfileSwitch;
        }
    }

    private /* synthetic */ Key(long j) {
        this.keyCode = j;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static java.lang.String m4176toStringimpl(long j) {
        return "Key code: " + j;
    }

    public java.lang.String toString() {
        return m4176toStringimpl(this.keyCode);
    }
}
