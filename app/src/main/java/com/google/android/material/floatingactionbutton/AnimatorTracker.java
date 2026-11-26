package com.google.android.material.floatingactionbutton;

/* JADX INFO: loaded from: classes2.dex */
class AnimatorTracker {
    private android.animation.Animator currentAnimator;

    public void clear() {
        this.currentAnimator = null;
    }

    AnimatorTracker() {
    }

    public void onNextAnimationStart(android.animation.Animator animator) {
        cancelCurrent();
        this.currentAnimator = animator;
    }

    public void cancelCurrent() {
        android.animation.Animator animator = this.currentAnimator;
        if (animator != null) {
            animator.cancel();
        }
    }
}
