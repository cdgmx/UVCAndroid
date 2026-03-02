package com.herohan.uvcapp;

import com.serenegiant.usb.UVCControl;

/**
 * Camera2-like class that describes the static properties of a UVC camera device.
 *
 * <p>Populated from the device's UVC descriptor after the camera is opened.
 * Delivered to the application via
 * {@link ICameraHelper.StateCallback#onCameraCharacteristicsAvailable(android.hardware.usb.UsbDevice, CameraCharacteristics)}.
 *
 * <p>Use this to determine which controls are supported by the connected device and their
 * valid value ranges before building a {@link CameraControlConfig}.
 */
public final class CameraCharacteristics {

    // Zoom
    private final boolean mZoomAbsoluteSupported;
    private final int mZoomAbsoluteMin;
    private final int mZoomAbsoluteMax;
    private final int mZoomAbsoluteDef;

    // Focus
    private final boolean mFocusAbsoluteSupported;
    private final int mFocusAbsoluteMin;
    private final int mFocusAbsoluteMax;
    private final int mFocusAbsoluteDef;
    private final boolean mFocusAutoSupported;

    // Exposure
    private final boolean mExposureTimeAbsoluteSupported;
    private final int mExposureTimeAbsoluteMin;
    private final int mExposureTimeAbsoluteMax;
    private final int mExposureTimeAbsoluteDef;
    private final boolean mAutoExposureModeSupported;

    // White Balance
    private final boolean mWhiteBalanceSupported;
    private final int mWhiteBalanceMin;
    private final int mWhiteBalanceMax;
    private final int mWhiteBalanceDef;
    private final boolean mWhiteBalanceAutoSupported;

    // Brightness
    private final boolean mBrightnessSupported;
    private final int mBrightnessMin;
    private final int mBrightnessMax;
    private final int mBrightnessDef;

    // Contrast
    private final boolean mContrastSupported;
    private final int mContrastMin;
    private final int mContrastMax;
    private final int mContrastDef;

    // Iris
    private final boolean mIrisAbsoluteSupported;
    private final int mIrisAbsoluteMin;
    private final int mIrisAbsoluteMax;
    private final int mIrisAbsoluteDef;

    static CameraCharacteristics from(UVCControl control) {
        return new CameraCharacteristics(control);
    }

    private CameraCharacteristics(UVCControl control) {
        // Zoom
        mZoomAbsoluteSupported = control.isZoomAbsoluteEnable();
        int[] zoomLimit = mZoomAbsoluteSupported ? control.updateZoomAbsoluteLimit() : null;
        mZoomAbsoluteMin = zoomLimit != null ? zoomLimit[0] : 0;
        mZoomAbsoluteMax = zoomLimit != null ? zoomLimit[1] : 0;
        mZoomAbsoluteDef = zoomLimit != null ? zoomLimit[2] : 0;

        // Focus
        mFocusAbsoluteSupported = control.isFocusAbsoluteEnable();
        int[] focusLimit = mFocusAbsoluteSupported ? control.updateFocusAbsoluteLimit() : null;
        mFocusAbsoluteMin = focusLimit != null ? focusLimit[0] : 0;
        mFocusAbsoluteMax = focusLimit != null ? focusLimit[1] : 0;
        mFocusAbsoluteDef = focusLimit != null ? focusLimit[2] : 0;
        mFocusAutoSupported = control.isFocusAutoEnable();

        // Exposure
        mExposureTimeAbsoluteSupported = control.isExposureTimeAbsoluteEnable();
        int[] exposureLimit = mExposureTimeAbsoluteSupported ? control.updateExposureTimeAbsoluteLimit() : null;
        mExposureTimeAbsoluteMin = exposureLimit != null ? exposureLimit[0] : 0;
        mExposureTimeAbsoluteMax = exposureLimit != null ? exposureLimit[1] : 0;
        mExposureTimeAbsoluteDef = exposureLimit != null ? exposureLimit[2] : 0;
        mAutoExposureModeSupported = control.isAutoExposureModeEnable();

        // White Balance
        mWhiteBalanceSupported = control.isWhiteBalanceEnable();
        int[] wbLimit = mWhiteBalanceSupported ? control.updateWhiteBalanceLimit() : null;
        mWhiteBalanceMin = wbLimit != null ? wbLimit[0] : 0;
        mWhiteBalanceMax = wbLimit != null ? wbLimit[1] : 0;
        mWhiteBalanceDef = wbLimit != null ? wbLimit[2] : 0;
        mWhiteBalanceAutoSupported = control.isWhiteBalanceAutoEnable();

        // Brightness
        mBrightnessSupported = control.isBrightnessEnable();
        int[] brightnessLimit = mBrightnessSupported ? control.updateBrightnessLimit() : null;
        mBrightnessMin = brightnessLimit != null ? brightnessLimit[0] : 0;
        mBrightnessMax = brightnessLimit != null ? brightnessLimit[1] : 0;
        mBrightnessDef = brightnessLimit != null ? brightnessLimit[2] : 0;

        // Contrast
        mContrastSupported = control.isContrastEnable();
        int[] contrastLimit = mContrastSupported ? control.updateContrastLimit() : null;
        mContrastMin = contrastLimit != null ? contrastLimit[0] : 0;
        mContrastMax = contrastLimit != null ? contrastLimit[1] : 0;
        mContrastDef = contrastLimit != null ? contrastLimit[2] : 0;

        // Iris
        mIrisAbsoluteSupported = control.isIrisAbsoluteEnable();
        int[] irisLimit = mIrisAbsoluteSupported ? control.updateIrisAbsoluteLimit() : null;
        mIrisAbsoluteMin = irisLimit != null ? irisLimit[0] : 0;
        mIrisAbsoluteMax = irisLimit != null ? irisLimit[1] : 0;
        mIrisAbsoluteDef = irisLimit != null ? irisLimit[2] : 0;
    }

    // ---------------------------------------------------------------------------------
    // Zoom
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports absolute zoom control. */
    public boolean isZoomAbsoluteSupported() {
        return mZoomAbsoluteSupported;
    }

    /** Returns the minimum value for the absolute zoom control, or 0 if unsupported. */
    public int getZoomAbsoluteMin() {
        return mZoomAbsoluteMin;
    }

    /** Returns the maximum value for the absolute zoom control, or 0 if unsupported. */
    public int getZoomAbsoluteMax() {
        return mZoomAbsoluteMax;
    }

    /** Returns the hardware default for the absolute zoom control, or 0 if unsupported. */
    public int getZoomAbsoluteDefault() {
        return mZoomAbsoluteDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for the absolute zoom
     * control, or {@code null} if the control is not supported by this device.
     */
    public int[] getZoomAbsoluteRange() {
        return mZoomAbsoluteSupported
                ? new int[]{mZoomAbsoluteMin, mZoomAbsoluteMax, mZoomAbsoluteDef}
                : null;
    }

    // ---------------------------------------------------------------------------------
    // Focus
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports absolute focus distance control. */
    public boolean isFocusAbsoluteSupported() {
        return mFocusAbsoluteSupported;
    }

    /** Returns the minimum focus distance in absolute units, or 0 if unsupported. */
    public int getFocusAbsoluteMin() {
        return mFocusAbsoluteMin;
    }

    /** Returns the maximum focus distance in absolute units, or 0 if unsupported. */
    public int getFocusAbsoluteMax() {
        return mFocusAbsoluteMax;
    }

    /** Returns the hardware default for focus distance, or 0 if unsupported. */
    public int getFocusAbsoluteDefault() {
        return mFocusAbsoluteDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for absolute focus distance,
     * or {@code null} if unsupported.
     */
    public int[] getFocusAbsoluteRange() {
        return mFocusAbsoluteSupported
                ? new int[]{mFocusAbsoluteMin, mFocusAbsoluteMax, mFocusAbsoluteDef}
                : null;
    }

    /** Returns {@code true} if this device supports auto-focus. */
    public boolean isFocusAutoSupported() {
        return mFocusAutoSupported;
    }

    // ---------------------------------------------------------------------------------
    // Exposure
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports absolute exposure time control. */
    public boolean isExposureTimeAbsoluteSupported() {
        return mExposureTimeAbsoluteSupported;
    }

    /**
     * Returns the minimum absolute exposure time in 100 µs units (e.g. 1 = 0.1 ms),
     * or 0 if unsupported.
     */
    public int getExposureTimeAbsoluteMin() {
        return mExposureTimeAbsoluteMin;
    }

    /** Returns the maximum absolute exposure time, or 0 if unsupported. */
    public int getExposureTimeAbsoluteMax() {
        return mExposureTimeAbsoluteMax;
    }

    /** Returns the hardware default for absolute exposure time, or 0 if unsupported. */
    public int getExposureTimeAbsoluteDefault() {
        return mExposureTimeAbsoluteDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for absolute exposure time,
     * or {@code null} if unsupported.
     */
    public int[] getExposureTimeAbsoluteRange() {
        return mExposureTimeAbsoluteSupported
                ? new int[]{mExposureTimeAbsoluteMin, mExposureTimeAbsoluteMax, mExposureTimeAbsoluteDef}
                : null;
    }

    /**
     * Returns {@code true} if this device supports auto-exposure mode selection
     * (manual / auto / shutter-priority / aperture-priority).
     */
    public boolean isAutoExposureModeSupported() {
        return mAutoExposureModeSupported;
    }

    // ---------------------------------------------------------------------------------
    // White Balance
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports white balance temperature control. */
    public boolean isWhiteBalanceSupported() {
        return mWhiteBalanceSupported;
    }

    /** Returns the minimum white balance temperature in Kelvin, or 0 if unsupported. */
    public int getWhiteBalanceMin() {
        return mWhiteBalanceMin;
    }

    /** Returns the maximum white balance temperature in Kelvin, or 0 if unsupported. */
    public int getWhiteBalanceMax() {
        return mWhiteBalanceMax;
    }

    /** Returns the hardware default white balance temperature, or 0 if unsupported. */
    public int getWhiteBalanceDefault() {
        return mWhiteBalanceDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for white balance temperature,
     * or {@code null} if unsupported.
     */
    public int[] getWhiteBalanceRange() {
        return mWhiteBalanceSupported
                ? new int[]{mWhiteBalanceMin, mWhiteBalanceMax, mWhiteBalanceDef}
                : null;
    }

    /** Returns {@code true} if this device supports automatic white balance. */
    public boolean isWhiteBalanceAutoSupported() {
        return mWhiteBalanceAutoSupported;
    }

    // ---------------------------------------------------------------------------------
    // Brightness
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports brightness control. */
    public boolean isBrightnessSupported() {
        return mBrightnessSupported;
    }

    /** Returns the minimum brightness value, or 0 if unsupported. */
    public int getBrightnessMin() {
        return mBrightnessMin;
    }

    /** Returns the maximum brightness value, or 0 if unsupported. */
    public int getBrightnessMax() {
        return mBrightnessMax;
    }

    /** Returns the hardware default brightness, or 0 if unsupported. */
    public int getBrightnessDefault() {
        return mBrightnessDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for brightness,
     * or {@code null} if unsupported.
     */
    public int[] getBrightnessRange() {
        return mBrightnessSupported
                ? new int[]{mBrightnessMin, mBrightnessMax, mBrightnessDef}
                : null;
    }

    // ---------------------------------------------------------------------------------
    // Contrast
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports contrast control. */
    public boolean isContrastSupported() {
        return mContrastSupported;
    }

    /** Returns the minimum contrast value, or 0 if unsupported. */
    public int getContrastMin() {
        return mContrastMin;
    }

    /** Returns the maximum contrast value, or 0 if unsupported. */
    public int getContrastMax() {
        return mContrastMax;
    }

    /** Returns the hardware default contrast, or 0 if unsupported. */
    public int getContrastDefault() {
        return mContrastDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for contrast,
     * or {@code null} if unsupported.
     */
    public int[] getContrastRange() {
        return mContrastSupported
                ? new int[]{mContrastMin, mContrastMax, mContrastDef}
                : null;
    }

    // ---------------------------------------------------------------------------------
    // Iris
    // ---------------------------------------------------------------------------------

    /** Returns {@code true} if this device supports absolute iris (aperture) control. */
    public boolean isIrisAbsoluteSupported() {
        return mIrisAbsoluteSupported;
    }

    /** Returns the minimum iris value in units of 1/100 f-stop, or 0 if unsupported. */
    public int getIrisAbsoluteMin() {
        return mIrisAbsoluteMin;
    }

    /** Returns the maximum iris value, or 0 if unsupported. */
    public int getIrisAbsoluteMax() {
        return mIrisAbsoluteMax;
    }

    /** Returns the hardware default iris, or 0 if unsupported. */
    public int getIrisAbsoluteDefault() {
        return mIrisAbsoluteDef;
    }

    /**
     * Returns a three-element array {@code {min, max, default}} for absolute iris,
     * or {@code null} if unsupported.
     */
    public int[] getIrisAbsoluteRange() {
        return mIrisAbsoluteSupported
                ? new int[]{mIrisAbsoluteMin, mIrisAbsoluteMax, mIrisAbsoluteDef}
                : null;
    }
}
