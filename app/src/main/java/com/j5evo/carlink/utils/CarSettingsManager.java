package com.j5evo.carlink.utils;

/* JADX INFO: compiled from: CarSettingsManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\ba\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\bE\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ'\u0010k\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0014\b\u0004\u0010l\u001a\u000e\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020h0mH\u0082\bJ\u000e\u0010o\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\u0010\u0010p\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J\u000e\u0010q\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u0014\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00040s2\u0006\u0010i\u001a\u00020jJ\u000e\u0010t\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000e\u0010u\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u0010\u0010v\u001a\u0004\u0018\u00010\u00042\u0006\u0010i\u001a\u00020jJ\u000e\u0010w\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000e\u0010x\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000e\u0010y\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000e\u0010z\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000e\u0010{\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000e\u0010|\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000e\u0010}\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000e\u0010~\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000e\u0010\u007f\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0081\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0082\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0083\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0084\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0085\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0088\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0089\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008a\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008b\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008c\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008d\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008e\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u008f\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u0012\u0010\u0090\u0001\u001a\u00030\u0091\u00012\u0006\u0010i\u001a\u00020jH\u0002J\u000f\u0010\u0092\u0001\u001a\u00020\u00042\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0093\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0095\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0096\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u0011\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010i\u001a\u00020jJ\u0011\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u00042\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u0099\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u009a\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u009b\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u009c\u0001\u001a\u00020\u00062\u0006\u0010i\u001a\u00020jJ\u0010\u0010\u009d\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010\u009f\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010 \u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¡\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¢\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010£\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¤\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¥\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¦\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010§\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010¨\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u0010\u0010©\u0001\u001a\u00030\u009e\u00012\u0006\u0010i\u001a\u00020jJ\u000f\u0010ª\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\u000f\u0010«\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\u000f\u0010¬\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\u000f\u0010\u00ad\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020jJ\u0018\u0010®\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¯\u0001\u001a\u00020\u0004J\u0018\u0010°\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010±\u0001\u001a\u00020\u0004J\u0018\u0010²\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010³\u0001\u001a\u00020\u0004J\u001a\u0010´\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\t\u0010µ\u0001\u001a\u0004\u0018\u00010\u0004J\u0018\u0010¶\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010·\u0001\u001a\u00020\u0004J\u0018\u0010¸\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¹\u0001\u001a\u00020\u0004J\u0018\u0010º\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010»\u0001\u001a\u00020\u0006J\u0018\u0010¼\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010½\u0001\u001a\u00020\u0006J\u0018\u0010¾\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¿\u0001\u001a\u00020\u0006J\u0018\u0010À\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0001\u001a\u00020\u0006J\u0018\u0010Â\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Ã\u0001\u001a\u00020\u0004J\u0018\u0010Ä\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Å\u0001\u001a\u00020\u0004J\u0018\u0010Æ\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010»\u0001\u001a\u00020\u0006J\u0018\u0010Ç\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010½\u0001\u001a\u00020\u0006J\u0018\u0010È\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¿\u0001\u001a\u00020\u0006J\u0018\u0010É\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0001\u001a\u00020\u0006J\u0018\u0010Ê\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¹\u0001\u001a\u00020\u0004J\u0019\u0010Ë\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Í\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Î\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ï\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ð\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ñ\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ò\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ó\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Ô\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0019\u0010Õ\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010Ì\u0001\u001a\u00030\u009e\u0001J\u0018\u0010Ö\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010»\u0001\u001a\u00020\u0006J\u0018\u0010×\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010½\u0001\u001a\u00020\u0006J\u0018\u0010Ø\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¿\u0001\u001a\u00020\u0006J\u0018\u0010Ù\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0001\u001a\u00020\u0006J\u001a\u0010Ú\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\t\u0010¹\u0001\u001a\u0004\u0018\u00010\u0004J\u001a\u0010Û\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\t\u0010Ü\u0001\u001a\u0004\u0018\u00010\u0004J\u0018\u0010Ý\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010»\u0001\u001a\u00020\u0006J\u0018\u0010Þ\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010½\u0001\u001a\u00020\u0006J\u0018\u0010ß\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010¿\u0001\u001a\u00020\u0006J\u0018\u0010à\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\u0007\u0010Á\u0001\u001a\u00020\u0006J\u0019\u0010á\u0001\u001a\u00020h2\u0006\u0010i\u001a\u00020j2\b\u0010â\u0001\u001a\u00030\u009e\u0001R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010d\"\u0004\be\u0010f¨\u0006ã\u0001"}, d2 = {"Lcom/j5evo/carlink/utils/CarSettingsManager;", "", "()V", "ACTION_SETTINGS_UPDATED", "", "FACTORY_CLOCK_POS_X", "", "FACTORY_CLOCK_POS_Y", "FACTORY_CLOCK_SCALE", "FACTORY_CLOCK_Z", "FACTORY_LOGO_POS_X", "FACTORY_LOGO_POS_Y", "FACTORY_LOGO_SCALE", "FACTORY_LOGO_Z", "FACTORY_SPEEDO_POS_X", "FACTORY_SPEEDO_POS_Y", "FACTORY_SPEEDO_SCALE", "FACTORY_SPEEDO_Z", "FACTORY_WEATHER_POS_X", "FACTORY_WEATHER_POS_Y", "FACTORY_WEATHER_SCALE", "FACTORY_WEATHER_Z", "KEY_AI_VOICE_GENDER", "KEY_APP_THEME", "KEY_BG_COLOR", "KEY_BG_IMAGE_URI", "KEY_BG_TYPE", "KEY_CAR_NAME", "KEY_CLOCK_POS_X", "KEY_CLOCK_POS_Y", "KEY_CLOCK_SCALE", "KEY_CLOCK_Z", "KEY_DASHBOARD_THEME", "KEY_DEFAULT_AUTO_LOCKED_V6", "KEY_DEFAULT_BG_COLOR", "KEY_DEFAULT_BG_IMAGE_URI", "KEY_DEFAULT_BG_TYPE", "KEY_DEFAULT_CLOCK_POS_X", "KEY_DEFAULT_CLOCK_POS_Y", "KEY_DEFAULT_CLOCK_SCALE", "KEY_DEFAULT_LOGO_POS_X", "KEY_DEFAULT_LOGO_POS_Y", "KEY_DEFAULT_LOGO_SCALE", "KEY_DEFAULT_SHOW_AI", "KEY_DEFAULT_SHOW_BROWSER", "KEY_DEFAULT_SHOW_CLOCK", "KEY_DEFAULT_SHOW_GAMES", "KEY_DEFAULT_SHOW_LYRICS", "KEY_DEFAULT_SHOW_NETFLIX", "KEY_DEFAULT_SHOW_SPEEDO", "KEY_DEFAULT_SHOW_SPKLU", "KEY_DEFAULT_SHOW_WEATHER", "KEY_DEFAULT_SHOW_YOUTUBE", "KEY_DEFAULT_SPEEDO_POS_X", "KEY_DEFAULT_SPEEDO_POS_Y", "KEY_DEFAULT_SPEEDO_SCALE", "KEY_DEFAULT_WEATHER_POS_X", "KEY_DEFAULT_WEATHER_POS_Y", "KEY_DEFAULT_WEATHER_SCALE", "KEY_DEFAULT_WELCOME_VOICE", "KEY_GEMINI_API_KEY", "KEY_HAS_CUSTOM_DEFAULT_LAYOUT", "KEY_LAYOUT_V4_CALIBRATED", "KEY_LOGO_POS_X", "KEY_LOGO_POS_Y", "KEY_LOGO_SCALE", "KEY_LOGO_Z", "KEY_OWNER_NAME", "KEY_SHOW_AI", "KEY_SHOW_BROWSER", "KEY_SHOW_CLOCK", "KEY_SHOW_GAMES", "KEY_SHOW_LYRICS", "KEY_SHOW_NETFLIX", "KEY_SHOW_SPEEDO", "KEY_SHOW_SPKLU", "KEY_SHOW_WEATHER", "KEY_SHOW_YOUTUBE", "KEY_SPEEDO_POS_X", "KEY_SPEEDO_POS_Y", "KEY_SPEEDO_SCALE", "KEY_SPEEDO_Z", "KEY_SPKLU_DEFAULT_INITIALIZED_V2", "KEY_VIDEO_FOLDER_NAME", "KEY_VIDEO_FOLDER_URI", "KEY_WEATHER_POS_X", "KEY_WEATHER_POS_Y", "KEY_WEATHER_SCALE", "KEY_WEATHER_Z", "KEY_WELCOME_VOICE_ENABLED", "PREFS_NAME", "THEME_CUSTOM_1", "THEME_CUSTOM_2", "THEME_CYBER", "THEME_LIQUID_GLASS", "THEME_MINIMALIST", "THEME_OEM", "THEME_RACING", "topWidgetZ", "getTopWidgetZ", "()F", "setTopWidgetZ", "(F)V", "deleteCustomDefaultLayout", "", "context", "Landroid/content/Context;", "editPrefs", "block", "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "ensureCurrentAsDefaultLocked", "ensureLayoutMigrationV4", "getAiVoiceGender", "getAllWelcomeGreetings", "", "getAppTheme", "getBgColor", "getBgImageUri", "getBgType", "getCarName", "getClockPosX", "getClockPosY", "getClockScale", "getClockZ", "getDashboardTheme", "getDefaultClockPosX", "getDefaultClockPosY", "getDefaultClockScale", "getDefaultLogoPosX", "getDefaultLogoPosY", "getDefaultLogoScale", "getDefaultSpeedoPosX", "getDefaultSpeedoPosY", "getDefaultSpeedoScale", "getDefaultWeatherPosX", "getDefaultWeatherPosY", "getDefaultWeatherScale", "getGeminiApiKey", "getLogoPosX", "getLogoPosY", "getLogoScale", "getLogoZ", "getOwnerName", "getPrefs", "Landroid/content/SharedPreferences;", "getRandomWelcomeGreeting", "getSpeedoPosX", "getSpeedoPosY", "getSpeedoScale", "getSpeedoZ", "getVideoFolderName", "getVideoFolderUri", "getWeatherPosX", "getWeatherPosY", "getWeatherScale", "getWeatherZ", "hasCustomDefaultLayout", "", "isShowAi", "isShowBrowser", "isShowClock", "isShowGames", "isShowLyrics", "isShowNetflix", "isShowSpeedo", "isShowSpklu", "isShowWeather", "isShowYoutube", "isWelcomeVoiceEnabled", "notifySettingsUpdated", "resetToFactoryLayout", "resetWidgetLayout", "saveCurrentAsDefaultLayout", "setAiVoiceGender", androidx.autofill.HintConstants.AUTOFILL_HINT_GENDER, "setAppTheme", "theme", "setBgColor", "colorHex", "setBgImageUri", "uriString", "setBgType", "type", "setCarName", androidx.autofill.HintConstants.AUTOFILL_HINT_NAME, "setClockPosX", "x", "setClockPosY", "y", "setClockScale", "scale", "setClockZ", "z", "setDashboardTheme", "themeId", "setGeminiApiKey", "key", "setLogoPosX", "setLogoPosY", "setLogoScale", "setLogoZ", "setOwnerName", "setShowAi", "show", "setShowBrowser", "setShowClock", "setShowGames", "setShowLyrics", "setShowNetflix", "setShowSpeedo", "setShowSpklu", "setShowWeather", "setShowYoutube", "setSpeedoPosX", "setSpeedoPosY", "setSpeedoScale", "setSpeedoZ", "setVideoFolderName", "setVideoFolderUri", "uri", "setWeatherPosX", "setWeatherPosY", "setWeatherScale", "setWeatherZ", "setWelcomeVoiceEnabled", "enabled", "app_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CarSettingsManager {
    public static final java.lang.String ACTION_SETTINGS_UPDATED = "com.j5evo.carlink.ACTION_SETTINGS_UPDATED";
    public static final float FACTORY_CLOCK_POS_X = 0.0f;
    public static final float FACTORY_CLOCK_POS_Y = 0.0f;
    public static final float FACTORY_CLOCK_SCALE = 1.0f;
    public static final float FACTORY_CLOCK_Z = 0.0f;
    public static final float FACTORY_LOGO_POS_X = 0.0f;
    public static final float FACTORY_LOGO_POS_Y = 0.0f;
    public static final float FACTORY_LOGO_SCALE = 1.0f;
    public static final float FACTORY_LOGO_Z = 11.0f;
    public static final float FACTORY_SPEEDO_POS_X = 118.0f;
    public static final float FACTORY_SPEEDO_POS_Y = 19.0f;
    public static final float FACTORY_SPEEDO_SCALE = 1.0f;
    public static final float FACTORY_SPEEDO_Z = 15.0f;
    public static final float FACTORY_WEATHER_POS_X = -91.0f;
    public static final float FACTORY_WEATHER_POS_Y = 16.0f;
    public static final float FACTORY_WEATHER_SCALE = 0.8f;
    public static final float FACTORY_WEATHER_Z = 14.0f;
    public static final java.lang.String KEY_AI_VOICE_GENDER = "key_ai_voice_gender";
    public static final java.lang.String KEY_APP_THEME = "key_app_theme";
    public static final java.lang.String KEY_BG_COLOR = "key_bg_color";
    public static final java.lang.String KEY_BG_IMAGE_URI = "key_bg_image_uri";
    public static final java.lang.String KEY_BG_TYPE = "key_bg_type";
    public static final java.lang.String KEY_CAR_NAME = "key_car_name";
    public static final java.lang.String KEY_CLOCK_POS_X = "key_clock_pos_x";
    public static final java.lang.String KEY_CLOCK_POS_Y = "key_clock_pos_y";
    public static final java.lang.String KEY_CLOCK_SCALE = "key_clock_scale";
    public static final java.lang.String KEY_CLOCK_Z = "key_clock_z";
    public static final java.lang.String KEY_DASHBOARD_THEME = "key_dashboard_theme";
    private static final java.lang.String KEY_DEFAULT_AUTO_LOCKED_V6 = "key_default_auto_locked_v6";
    public static final java.lang.String KEY_DEFAULT_BG_COLOR = "key_default_bg_color";
    public static final java.lang.String KEY_DEFAULT_BG_IMAGE_URI = "key_default_bg_image_uri";
    public static final java.lang.String KEY_DEFAULT_BG_TYPE = "key_default_bg_type";
    public static final java.lang.String KEY_DEFAULT_CLOCK_POS_X = "key_default_clock_pos_x";
    public static final java.lang.String KEY_DEFAULT_CLOCK_POS_Y = "key_default_clock_pos_y";
    public static final java.lang.String KEY_DEFAULT_CLOCK_SCALE = "key_default_clock_scale";
    public static final java.lang.String KEY_DEFAULT_LOGO_POS_X = "key_default_logo_pos_x";
    public static final java.lang.String KEY_DEFAULT_LOGO_POS_Y = "key_default_logo_pos_y";
    public static final java.lang.String KEY_DEFAULT_LOGO_SCALE = "key_default_logo_scale";
    public static final java.lang.String KEY_DEFAULT_SHOW_AI = "key_default_show_ai";
    public static final java.lang.String KEY_DEFAULT_SHOW_BROWSER = "key_default_show_browser";
    public static final java.lang.String KEY_DEFAULT_SHOW_CLOCK = "key_default_show_clock";
    public static final java.lang.String KEY_DEFAULT_SHOW_GAMES = "key_default_show_games";
    public static final java.lang.String KEY_DEFAULT_SHOW_LYRICS = "key_default_show_lyrics";
    public static final java.lang.String KEY_DEFAULT_SHOW_NETFLIX = "key_default_show_netflix";
    public static final java.lang.String KEY_DEFAULT_SHOW_SPEEDO = "key_default_show_speedo";
    public static final java.lang.String KEY_DEFAULT_SHOW_SPKLU = "key_default_show_spklu";
    public static final java.lang.String KEY_DEFAULT_SHOW_WEATHER = "key_default_show_weather";
    public static final java.lang.String KEY_DEFAULT_SHOW_YOUTUBE = "key_default_show_youtube";
    public static final java.lang.String KEY_DEFAULT_SPEEDO_POS_X = "key_default_speedo_pos_x";
    public static final java.lang.String KEY_DEFAULT_SPEEDO_POS_Y = "key_default_speedo_pos_y";
    public static final java.lang.String KEY_DEFAULT_SPEEDO_SCALE = "key_default_speedo_scale";
    public static final java.lang.String KEY_DEFAULT_WEATHER_POS_X = "key_default_weather_pos_x";
    public static final java.lang.String KEY_DEFAULT_WEATHER_POS_Y = "key_default_weather_pos_y";
    public static final java.lang.String KEY_DEFAULT_WEATHER_SCALE = "key_default_weather_scale";
    public static final java.lang.String KEY_DEFAULT_WELCOME_VOICE = "key_default_welcome_voice";
    public static final java.lang.String KEY_GEMINI_API_KEY = "key_gemini_api_key";
    public static final java.lang.String KEY_HAS_CUSTOM_DEFAULT_LAYOUT = "key_has_custom_default_layout";
    private static final java.lang.String KEY_LAYOUT_V4_CALIBRATED = "key_layout_v4_calibrated";
    public static final java.lang.String KEY_LOGO_POS_X = "key_logo_pos_x";
    public static final java.lang.String KEY_LOGO_POS_Y = "key_logo_pos_y";
    public static final java.lang.String KEY_LOGO_SCALE = "key_logo_scale";
    public static final java.lang.String KEY_LOGO_Z = "key_logo_z";
    public static final java.lang.String KEY_OWNER_NAME = "key_owner_name";
    public static final java.lang.String KEY_SHOW_AI = "key_show_ai";
    public static final java.lang.String KEY_SHOW_BROWSER = "key_show_browser";
    public static final java.lang.String KEY_SHOW_CLOCK = "key_show_clock";
    public static final java.lang.String KEY_SHOW_GAMES = "key_show_games";
    public static final java.lang.String KEY_SHOW_LYRICS = "key_show_lyrics";
    public static final java.lang.String KEY_SHOW_NETFLIX = "key_show_netflix";
    public static final java.lang.String KEY_SHOW_SPEEDO = "key_show_speedo";
    public static final java.lang.String KEY_SHOW_SPKLU = "key_show_spklu";
    public static final java.lang.String KEY_SHOW_WEATHER = "key_show_weather";
    public static final java.lang.String KEY_SHOW_YOUTUBE = "key_show_youtube";
    public static final java.lang.String KEY_SPEEDO_POS_X = "key_speedo_pos_x";
    public static final java.lang.String KEY_SPEEDO_POS_Y = "key_speedo_pos_y";
    public static final java.lang.String KEY_SPEEDO_SCALE = "key_speedo_scale";
    public static final java.lang.String KEY_SPEEDO_Z = "key_speedo_z";
    private static final java.lang.String KEY_SPKLU_DEFAULT_INITIALIZED_V2 = "key_spklu_default_initialized_v2";
    public static final java.lang.String KEY_VIDEO_FOLDER_NAME = "key_video_folder_name";
    public static final java.lang.String KEY_VIDEO_FOLDER_URI = "key_video_folder_uri";
    public static final java.lang.String KEY_WEATHER_POS_X = "key_weather_pos_x";
    public static final java.lang.String KEY_WEATHER_POS_Y = "key_weather_pos_y";
    public static final java.lang.String KEY_WEATHER_SCALE = "key_weather_scale";
    public static final java.lang.String KEY_WEATHER_Z = "key_weather_z";
    public static final java.lang.String KEY_WELCOME_VOICE_ENABLED = "key_welcome_voice_enabled";
    private static final java.lang.String PREFS_NAME = "j5evo_carlink_prefs";
    public static final java.lang.String THEME_CUSTOM_1 = "CUSTOM_1";
    public static final java.lang.String THEME_CUSTOM_2 = "CUSTOM_2";
    public static final java.lang.String THEME_CYBER = "CYBERPUNK";
    public static final java.lang.String THEME_LIQUID_GLASS = "LIQUID_GLASS";
    public static final java.lang.String THEME_MINIMALIST = "MINIMALIST_SUPERCAR";
    public static final java.lang.String THEME_OEM = "OEM_LUXURY";
    public static final java.lang.String THEME_RACING = "RACING_PERFORMANCE";
    public static final com.j5evo.carlink.utils.CarSettingsManager INSTANCE = new com.j5evo.carlink.utils.CarSettingsManager();
    private static float topWidgetZ = 10.0f;
    public static final int $stable = 8;

    public final float getTopWidgetZ() {
        return topWidgetZ;
    }

    public final void setTopWidgetZ(float f) {
        topWidgetZ = f;
    }

    private CarSettingsManager() {
    }

    private final android.content.SharedPreferences getPrefs(android.content.Context context) {
        android.content.SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS_NAME, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences;
    }

    public final void notifySettingsUpdated(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        try {
            android.content.Intent intent = new android.content.Intent(ACTION_SETTINGS_UPDATED);
            intent.setPackage(context.getPackageName());
            context.sendBroadcast(intent);
        } catch (java.lang.Exception unused) {
        }
    }

    private final void editPrefs(android.content.Context context, kotlin.jvm.functions.Function1<? super android.content.SharedPreferences.Editor, kotlin.Unit> block) {
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        block.invoke(editorEdit);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final boolean isWelcomeVoiceEnabled(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_WELCOME_VOICE_ENABLED, true);
    }

    public final java.util.List<java.lang.String> getAllWelcomeGreetings(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String ownerName = getOwnerName(context);
        java.lang.String carName = getCarName(context);
        return kotlin.collections.CollectionsKt.listOf((java.lang.Object[]) new java.lang.String[]{"Halo " + ownerName + ", sudah kembali lagi nih ke mobil kesayangan " + carName + ". Mau pergi ke mana kita hari ini " + ownerName + "? Nyari tempat ngopi yang enak, atau mau jalan-jalan santai saja nih?", "Halo " + ownerName + ", balik lagi kita! Lagi bepergian bareng keluarga ya? Salam hangat buat seluruh keluarga ya! Buat anak-anak, yuk duduk rapi dan pakai sabuk pengaman, kita siap meluncur dan pasti seru banget!", "Hai " + ownerName + "! Asik banget bisa nemenin perjalanan lagi di " + carName + ". Mau urusan kerjaan, kulineran, atau mau traveling nih? Yang penting tetap fokus, santai, dan nikmati perjalanannya ya!", "Halo " + ownerName + ", senang sekali bisa ketemu lagi! Mobil " + carName + " sudah siap tempur menemani aktivitas Anda hari ini. Jangan lupa putar musik favorit, duduk nyaman, dan semoga harimu lancar jaya ya " + ownerName + "!", "Hai " + ownerName + "! Selamat datang kembali di " + carName + ". Kalau lelah beraktivitas seharian, rileks dulu sejenak, atur AC biar adem, dan kita jalan santai sambil menikmati perjalanan.", "Selamat datang kembali " + ownerName + " di mobil kesayangan " + carName + "! Hari baru, semangat baru. Ke mana pun rute kita hari ini, utamakan keselamatan dan semoga urusan Anda sukses selalu!"});
    }

    public final java.lang.String getRandomWelcomeGreeting(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return (java.lang.String) kotlin.collections.CollectionsKt.random(getAllWelcomeGreetings(context), kotlin.random.Random.INSTANCE);
    }

    public final java.lang.String getBgType(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_BG_TYPE, "IMAGE");
        return string == null ? "IMAGE" : string;
    }

    public final java.lang.String getBgColor(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_BG_COLOR, "#080F14");
        return string == null ? "#080F14" : string;
    }

    public final java.lang.String getBgImageUri(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getString(KEY_BG_IMAGE_URI, null);
    }

    public final boolean isShowYoutube(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_YOUTUBE, true);
    }

    public final boolean isShowBrowser(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_BROWSER, true);
    }

    public final boolean isShowNetflix(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_NETFLIX, true);
    }

    public final boolean isShowGames(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_GAMES, true);
    }

    public final boolean isShowSpklu(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences prefs = getPrefs(context);
        if (!prefs.getBoolean(KEY_SPKLU_DEFAULT_INITIALIZED_V2, false)) {
            prefs.edit().putBoolean(KEY_SPKLU_DEFAULT_INITIALIZED_V2, true).putBoolean(KEY_SHOW_SPKLU, false).apply();
            return false;
        }
        return prefs.getBoolean(KEY_SHOW_SPKLU, false);
    }

    public final boolean isShowSpeedo(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_SPEEDO, true);
    }

    public final boolean isShowWeather(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_WEATHER, true);
    }

    public final boolean isShowClock(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_CLOCK, true);
    }

    public final boolean isShowAi(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_AI, true);
    }

    public final java.lang.String getGeminiApiKey(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_GEMINI_API_KEY, null);
        java.lang.String string2 = string != null ? kotlin.text.StringsKt.trim((java.lang.CharSequence) string).toString() : null;
        java.lang.String str = string2;
        return (str == null || str.length() == 0 || kotlin.jvm.internal.Intrinsics.areEqual(string2, "AQ.Ab8RN6KhD3WiVEVO_yNutrycpS573XWq_ivqbycLlKyzy7ICsQ") || kotlin.jvm.internal.Intrinsics.areEqual(string2, "AQ.Ab8RN6IHa-Ln2a6Mfj5KlDjsKmHrKqroBRtDrEFRa6TYaR5eKQ") || kotlin.jvm.internal.Intrinsics.areEqual(string2, "AQ.Ab8RN6Lg3benAirf_XVNzLslaEapOlgh0NTVhT-lGZ0Aa8WS3w")) ? "AQ.Ab8RN6K_3tAbF7azLFdWASC9GE_qWoHAJ5MXtiNkjvnwQNA2Yw" : string2;
    }

    public final java.lang.String getOwnerName(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_OWNER_NAME, null);
        java.lang.String string2 = string != null ? kotlin.text.StringsKt.trim((java.lang.CharSequence) string).toString() : null;
        java.lang.String str = string2;
        if (str != null && str.length() != 0) {
            return string2;
        }
        java.lang.String string3 = kotlin.text.StringsKt.trim((java.lang.CharSequence) com.j5evo.carlink.license.LicenseManager.INSTANCE.getUserName(context)).toString();
        if (string3.length() > 0) {
            return kotlin.text.StringsKt.startsWith(string3, "Bos ", true) ? string3 : "Bos " + string3;
        }
        return "Bos";
    }

    public final java.lang.String getCarName(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_CAR_NAME, "J5");
        return (string == null || kotlin.text.StringsKt.isBlank(string)) ? "J5" : kotlin.text.StringsKt.trim((java.lang.CharSequence) string).toString();
    }

    public final java.lang.String getAiVoiceGender(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_AI_VOICE_GENDER, "FEMALE");
        return string == null ? "FEMALE" : string;
    }

    public final java.lang.String getAppTheme(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_APP_THEME, THEME_CYBER);
        return string == null ? THEME_CYBER : string;
    }

    public final boolean isShowLyrics(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_SHOW_LYRICS, true);
    }

    public final java.lang.String getVideoFolderUri(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getString(KEY_VIDEO_FOLDER_URI, null);
    }

    public final java.lang.String getVideoFolderName(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getString(KEY_VIDEO_FOLDER_NAME, null);
    }

    private final void ensureLayoutMigrationV4(android.content.Context context) {
        android.content.SharedPreferences prefs = getPrefs(context);
        if (prefs.getBoolean(KEY_LAYOUT_V4_CALIBRATED, false)) {
            return;
        }
        android.content.SharedPreferences.Editor editorPutBoolean = prefs.edit().putBoolean(KEY_LAYOUT_V4_CALIBRATED, true);
        if (!hasCustomDefaultLayout(context)) {
            editorPutBoolean.putFloat(KEY_SPEEDO_POS_X, 118.0f).putFloat(KEY_SPEEDO_POS_Y, 19.0f).putFloat(KEY_SPEEDO_SCALE, 1.0f).putFloat(KEY_SPEEDO_Z, 15.0f).putFloat(KEY_WEATHER_POS_X, -91.0f).putFloat(KEY_WEATHER_POS_Y, 16.0f).putFloat(KEY_WEATHER_SCALE, 0.8f).putFloat(KEY_WEATHER_Z, 14.0f).putFloat(KEY_CLOCK_POS_X, 0.0f).putFloat(KEY_CLOCK_POS_Y, 0.0f).putFloat(KEY_CLOCK_SCALE, 1.0f).putFloat(KEY_CLOCK_Z, 0.0f).putFloat(KEY_LOGO_POS_X, 0.0f).putFloat(KEY_LOGO_POS_Y, 0.0f).putFloat(KEY_LOGO_SCALE, 1.0f).putFloat(KEY_LOGO_Z, 11.0f);
        }
        editorPutBoolean.apply();
    }

    public final float getSpeedoPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        ensureLayoutMigrationV4(context);
        return getPrefs(context).getFloat(KEY_SPEEDO_POS_X, 118.0f);
    }

    public final void setSpeedoPosX(android.content.Context context, float x) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_SPEEDO_POS_X, x).apply();
    }

    public final float getSpeedoPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        ensureLayoutMigrationV4(context);
        return getPrefs(context).getFloat(KEY_SPEEDO_POS_Y, 19.0f);
    }

    public final void setSpeedoPosY(android.content.Context context, float y) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_SPEEDO_POS_Y, y).apply();
    }

    public final float getWeatherPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        ensureLayoutMigrationV4(context);
        return getPrefs(context).getFloat(KEY_WEATHER_POS_X, -91.0f);
    }

    public final void setWeatherPosX(android.content.Context context, float x) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_WEATHER_POS_X, x).apply();
    }

    public final float getWeatherPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        ensureLayoutMigrationV4(context);
        return getPrefs(context).getFloat(KEY_WEATHER_POS_Y, 16.0f);
    }

    public final void setWeatherPosY(android.content.Context context, float y) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_WEATHER_POS_Y, y).apply();
    }

    public final float getClockPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_CLOCK_POS_X, 0.0f);
    }

    public final void setClockPosX(android.content.Context context, float x) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_CLOCK_POS_X, x).apply();
    }

    public final float getClockPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_CLOCK_POS_Y, 0.0f);
    }

    public final void setClockPosY(android.content.Context context, float y) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_CLOCK_POS_Y, y).apply();
    }

    public final float getSpeedoScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_SPEEDO_SCALE, 1.0f);
    }

    public final void setSpeedoScale(android.content.Context context, float scale) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_SPEEDO_SCALE, scale).apply();
    }

    public final float getWeatherScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_WEATHER_SCALE, 0.8f);
    }

    public final void setWeatherScale(android.content.Context context, float scale) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_WEATHER_SCALE, scale).apply();
    }

    public final float getClockScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_CLOCK_SCALE, 1.0f);
    }

    public final void setClockScale(android.content.Context context, float scale) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_CLOCK_SCALE, scale).apply();
    }

    public final float getSpeedoZ(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_SPEEDO_Z, 15.0f);
    }

    public final void setSpeedoZ(android.content.Context context, float z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_SPEEDO_Z, z).apply();
    }

    public final float getWeatherZ(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_WEATHER_Z, 14.0f);
    }

    public final void setWeatherZ(android.content.Context context, float z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_WEATHER_Z, z).apply();
    }

    public final float getClockZ(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_CLOCK_Z, 0.0f);
    }

    public final void setClockZ(android.content.Context context, float z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_CLOCK_Z, z).apply();
    }

    public final float getLogoPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_LOGO_POS_X, 0.0f);
    }

    public final void setLogoPosX(android.content.Context context, float x) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_LOGO_POS_X, x).apply();
    }

    public final float getLogoPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_LOGO_POS_Y, 0.0f);
    }

    public final void setLogoPosY(android.content.Context context, float y) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_LOGO_POS_Y, y).apply();
    }

    public final float getLogoScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_LOGO_SCALE, 1.0f);
    }

    public final void setLogoScale(android.content.Context context, float scale) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_LOGO_SCALE, scale).apply();
    }

    public final float getLogoZ(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_LOGO_Z, 0.0f);
    }

    public final void setLogoZ(android.content.Context context, float z) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putFloat(KEY_LOGO_Z, z).apply();
    }

    public final boolean hasCustomDefaultLayout(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getBoolean(KEY_HAS_CUSTOM_DEFAULT_LAYOUT, false);
    }

    public final void ensureCurrentAsDefaultLocked(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences prefs = getPrefs(context);
        if (prefs.getBoolean(KEY_DEFAULT_AUTO_LOCKED_V6, false)) {
            return;
        }
        setGeminiApiKey(context, "AQ.Ab8RN6Lg3benAirf_XVNzLslaEapOlgh0NTVhT-lGZ0Aa8WS3w");
        saveCurrentAsDefaultLayout(context);
        prefs.edit().putBoolean(KEY_DEFAULT_AUTO_LOCKED_V6, true).apply();
    }

    public final void saveCurrentAsDefaultLayout(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putBoolean(KEY_HAS_CUSTOM_DEFAULT_LAYOUT, true).putFloat(KEY_DEFAULT_SPEEDO_POS_X, getSpeedoPosX(context)).putFloat(KEY_DEFAULT_SPEEDO_POS_Y, getSpeedoPosY(context)).putFloat(KEY_DEFAULT_SPEEDO_SCALE, getSpeedoScale(context)).putFloat(KEY_DEFAULT_WEATHER_POS_X, getWeatherPosX(context)).putFloat(KEY_DEFAULT_WEATHER_POS_Y, getWeatherPosY(context)).putFloat(KEY_DEFAULT_WEATHER_SCALE, getWeatherScale(context)).putFloat(KEY_DEFAULT_CLOCK_POS_X, getClockPosX(context)).putFloat(KEY_DEFAULT_CLOCK_POS_Y, getClockPosY(context)).putFloat(KEY_DEFAULT_CLOCK_SCALE, getClockScale(context)).putFloat(KEY_DEFAULT_LOGO_POS_X, getLogoPosX(context)).putFloat(KEY_DEFAULT_LOGO_POS_Y, getLogoPosY(context)).putFloat(KEY_DEFAULT_LOGO_SCALE, getLogoScale(context)).putBoolean(KEY_DEFAULT_SHOW_SPKLU, isShowSpklu(context)).putBoolean(KEY_DEFAULT_SHOW_YOUTUBE, isShowYoutube(context)).putBoolean(KEY_DEFAULT_SHOW_BROWSER, isShowBrowser(context)).putBoolean(KEY_DEFAULT_SHOW_NETFLIX, isShowNetflix(context)).putBoolean(KEY_DEFAULT_SHOW_GAMES, isShowGames(context)).putBoolean(KEY_DEFAULT_SHOW_SPEEDO, isShowSpeedo(context)).putBoolean(KEY_DEFAULT_SHOW_WEATHER, isShowWeather(context)).putBoolean(KEY_DEFAULT_SHOW_CLOCK, isShowClock(context)).putBoolean(KEY_DEFAULT_SHOW_AI, isShowAi(context)).putBoolean(KEY_DEFAULT_SHOW_LYRICS, isShowLyrics(context)).putBoolean(KEY_DEFAULT_WELCOME_VOICE, isWelcomeVoiceEnabled(context)).putString(KEY_DEFAULT_BG_TYPE, getBgType(context)).putString(KEY_DEFAULT_BG_COLOR, getBgColor(context)).putString(KEY_DEFAULT_BG_IMAGE_URI, getBgImageUri(context)).apply();
        notifySettingsUpdated(context);
    }

    public final void deleteCustomDefaultLayout(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        getPrefs(context).edit().putBoolean(KEY_HAS_CUSTOM_DEFAULT_LAYOUT, false).remove(KEY_DEFAULT_SPEEDO_POS_X).remove(KEY_DEFAULT_SPEEDO_POS_Y).remove(KEY_DEFAULT_SPEEDO_SCALE).remove(KEY_DEFAULT_WEATHER_POS_X).remove(KEY_DEFAULT_WEATHER_POS_Y).remove(KEY_DEFAULT_WEATHER_SCALE).remove(KEY_DEFAULT_CLOCK_POS_X).remove(KEY_DEFAULT_CLOCK_POS_Y).remove(KEY_DEFAULT_CLOCK_SCALE).remove(KEY_DEFAULT_LOGO_POS_X).remove(KEY_DEFAULT_LOGO_POS_Y).remove(KEY_DEFAULT_LOGO_SCALE).remove(KEY_DEFAULT_SHOW_SPKLU).remove(KEY_DEFAULT_SHOW_YOUTUBE).remove(KEY_DEFAULT_SHOW_BROWSER).remove(KEY_DEFAULT_SHOW_NETFLIX).remove(KEY_DEFAULT_SHOW_GAMES).remove(KEY_DEFAULT_SHOW_SPEEDO).remove(KEY_DEFAULT_SHOW_WEATHER).remove(KEY_DEFAULT_SHOW_CLOCK).remove(KEY_DEFAULT_SHOW_AI).remove(KEY_DEFAULT_SHOW_LYRICS).remove(KEY_DEFAULT_WELCOME_VOICE).remove(KEY_DEFAULT_BG_TYPE).remove(KEY_DEFAULT_BG_COLOR).remove(KEY_DEFAULT_BG_IMAGE_URI).apply();
        resetToFactoryLayout(context);
        notifySettingsUpdated(context);
    }

    public final float getDefaultSpeedoPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_SPEEDO_POS_X, 118.0f);
    }

    public final float getDefaultSpeedoPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_SPEEDO_POS_Y, 19.0f);
    }

    public final float getDefaultSpeedoScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_SPEEDO_SCALE, 1.0f);
    }

    public final float getDefaultWeatherPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_WEATHER_POS_X, -91.0f);
    }

    public final float getDefaultWeatherPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_WEATHER_POS_Y, 16.0f);
    }

    public final float getDefaultWeatherScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_WEATHER_SCALE, 0.8f);
    }

    public final float getDefaultClockPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_CLOCK_POS_X, 0.0f);
    }

    public final float getDefaultClockPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_CLOCK_POS_Y, 0.0f);
    }

    public final float getDefaultClockScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_CLOCK_SCALE, 1.0f);
    }

    public final float getDefaultLogoPosX(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_LOGO_POS_X, 0.0f);
    }

    public final float getDefaultLogoPosY(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_LOGO_POS_Y, 0.0f);
    }

    public final float getDefaultLogoScale(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        return getPrefs(context).getFloat(KEY_DEFAULT_LOGO_SCALE, 1.0f);
    }

    public final void resetToFactoryLayout(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        setSpeedoPosX(context, 118.0f);
        setSpeedoPosY(context, 19.0f);
        setSpeedoScale(context, 1.0f);
        setSpeedoZ(context, 15.0f);
        setWeatherPosX(context, -91.0f);
        setWeatherPosY(context, 16.0f);
        setWeatherScale(context, 0.8f);
        setWeatherZ(context, 14.0f);
        setClockPosX(context, 0.0f);
        setClockPosY(context, 0.0f);
        setClockScale(context, 1.0f);
        setClockZ(context, 0.0f);
        setLogoPosX(context, 0.0f);
        setLogoPosY(context, 0.0f);
        setLogoScale(context, 1.0f);
        setLogoZ(context, 11.0f);
    }

    public final void resetWidgetLayout(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences prefs = getPrefs(context);
        if (hasCustomDefaultLayout(context)) {
            setSpeedoPosX(context, getDefaultSpeedoPosX(context));
            setSpeedoPosY(context, getDefaultSpeedoPosY(context));
            setSpeedoScale(context, getDefaultSpeedoScale(context));
            setWeatherPosX(context, getDefaultWeatherPosX(context));
            setWeatherPosY(context, getDefaultWeatherPosY(context));
            setWeatherScale(context, getDefaultWeatherScale(context));
            setClockPosX(context, getDefaultClockPosX(context));
            setClockPosY(context, getDefaultClockPosY(context));
            setClockScale(context, getDefaultClockScale(context));
            setLogoPosX(context, getDefaultLogoPosX(context));
            setLogoPosY(context, getDefaultLogoPosY(context));
            setLogoScale(context, getDefaultLogoScale(context));
            setShowSpklu(context, prefs.getBoolean(KEY_DEFAULT_SHOW_SPKLU, false));
            setShowYoutube(context, prefs.getBoolean(KEY_DEFAULT_SHOW_YOUTUBE, true));
            setShowBrowser(context, prefs.getBoolean(KEY_DEFAULT_SHOW_BROWSER, true));
            setShowNetflix(context, prefs.getBoolean(KEY_DEFAULT_SHOW_NETFLIX, true));
            setShowGames(context, prefs.getBoolean(KEY_DEFAULT_SHOW_GAMES, true));
            setShowSpeedo(context, prefs.getBoolean(KEY_DEFAULT_SHOW_SPEEDO, true));
            setShowWeather(context, prefs.getBoolean(KEY_DEFAULT_SHOW_WEATHER, true));
            setShowClock(context, prefs.getBoolean(KEY_DEFAULT_SHOW_CLOCK, true));
            setShowAi(context, prefs.getBoolean(KEY_DEFAULT_SHOW_AI, true));
            setShowLyrics(context, prefs.getBoolean(KEY_DEFAULT_SHOW_LYRICS, true));
            setWelcomeVoiceEnabled(context, prefs.getBoolean(KEY_DEFAULT_WELCOME_VOICE, true));
            java.lang.String string = prefs.getString(KEY_DEFAULT_BG_TYPE, "IMAGE");
            setBgType(context, string != null ? string : "IMAGE");
            java.lang.String string2 = prefs.getString(KEY_DEFAULT_BG_COLOR, "#080F14");
            setBgColor(context, string2 != null ? string2 : "#080F14");
            setBgImageUri(context, prefs.getString(KEY_DEFAULT_BG_IMAGE_URI, null));
        } else {
            resetToFactoryLayout(context);
            setShowSpklu(context, false);
            setShowYoutube(context, true);
            setShowBrowser(context, true);
            setShowNetflix(context, true);
            setShowGames(context, true);
            setShowSpeedo(context, true);
            setShowWeather(context, true);
            setShowClock(context, true);
            setShowAi(context, true);
            setShowLyrics(context, true);
            setWelcomeVoiceEnabled(context, true);
            setBgType(context, "IMAGE");
            setBgColor(context, "#080F14");
            setBgImageUri(context, null);
        }
        notifySettingsUpdated(context);
    }

    public final java.lang.String getDashboardTheme(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        java.lang.String string = getPrefs(context).getString(KEY_DASHBOARD_THEME, "CYBER_CYAN");
        return string == null ? "CYBER_CYAN" : string;
    }

    public final void setDashboardTheme(android.content.Context context, java.lang.String themeId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(themeId, "themeId");
        getPrefs(context).edit().putString(KEY_DASHBOARD_THEME, themeId).apply();
    }

    public final void setWelcomeVoiceEnabled(android.content.Context context, boolean enabled) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_WELCOME_VOICE_ENABLED, enabled);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setBgType(android.content.Context context, java.lang.String type) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(type, "type");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_BG_TYPE, type);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setBgColor(android.content.Context context, java.lang.String colorHex) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(colorHex, "colorHex");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_BG_COLOR, colorHex);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setBgImageUri(android.content.Context context, java.lang.String uriString) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_BG_IMAGE_URI, uriString);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowYoutube(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_YOUTUBE, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowBrowser(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_BROWSER, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowNetflix(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_NETFLIX, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowGames(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_GAMES, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowSpklu(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SPKLU_DEFAULT_INITIALIZED_V2, true);
        editorEdit.putBoolean(KEY_SHOW_SPKLU, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowSpeedo(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_SPEEDO, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowWeather(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_WEATHER, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowClock(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_CLOCK, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowAi(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_AI, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setGeminiApiKey(android.content.Context context, java.lang.String key) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_GEMINI_API_KEY, kotlin.text.StringsKt.trim((java.lang.CharSequence) key).toString());
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setOwnerName(android.content.Context context, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_OWNER_NAME, kotlin.text.StringsKt.trim((java.lang.CharSequence) name).toString());
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setCarName(android.content.Context context, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(name, "name");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_CAR_NAME, kotlin.text.StringsKt.trim((java.lang.CharSequence) name).toString());
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setAiVoiceGender(android.content.Context context, java.lang.String gender) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(gender, "gender");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_AI_VOICE_GENDER, gender);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setAppTheme(android.content.Context context, java.lang.String theme) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(theme, "theme");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_APP_THEME, theme);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setShowLyrics(android.content.Context context, boolean show) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putBoolean(KEY_SHOW_LYRICS, show);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setVideoFolderUri(android.content.Context context, java.lang.String uri) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_VIDEO_FOLDER_URI, uri);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }

    public final void setVideoFolderName(android.content.Context context, java.lang.String name) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.content.SharedPreferences.Editor editorEdit = getPrefs(context).edit();
        kotlin.jvm.internal.Intrinsics.checkNotNull(editorEdit);
        editorEdit.putString(KEY_VIDEO_FOLDER_NAME, name);
        editorEdit.apply();
        notifySettingsUpdated(context);
    }
}
