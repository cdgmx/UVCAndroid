package com.herohan.uvcapp;

import android.os.Bundle;

import androidx.annotation.IntDef;
import androidx.annotation.NonNull;

import com.serenegiant.usb.UVCControl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/**
 * Camera2-like configuration for UVC camera controls.
 *
 * <p>Bundles zoom, focus, exposure, and white balance settings that can be applied in a single
 * call via {@link ICameraHelper#setCameraControlConfig(CameraControlConfig)}. Only the
 * properties that have been explicitly set will be applied; un-set properties are left
 * unchanged on the device.
 *
 * <p>Example usage:
 * <pre>{@code
 * CameraControlConfig config = new CameraControlConfig()
 *     .setZoom(200)
 *     .setFocusAuto(false)
 *     .setFocusDistance(100)
 *     .setExposureMode(CameraControlConfig.EXPOSURE_MODE_APERTURE_PRIORITY)
 *     .setWhiteBalanceAuto(true);
 * cameraHelper.setCameraControlConfig(config);
 * }</pre>
 */
public class CameraControlConfig implements Cloneable {

    // ---------------------------------------------------------------------------------
    // Exposure mode constants — mirror UVCControl values for type-safe use
    // ---------------------------------------------------------------------------------

    @Retention(RetentionPolicy.SOURCE)
    @IntDef({EXPOSURE_MODE_MANUAL, EXPOSURE_MODE_AUTO,
            EXPOSURE_MODE_SHUTTER_PRIORITY, EXPOSURE_MODE_APERTURE_PRIORITY})
    public @interface ExposureMode {
    }

    /** Manual exposure time, manual iris. */
    public static final int EXPOSURE_MODE_MANUAL = UVCControl.UVC_AUTO_EXPOSURE_MODE_MANUAL;
    /** Automatic exposure time, automatic iris. */
    public static final int EXPOSURE_MODE_AUTO = UVCControl.UVC_AUTO_EXPOSURE_MODE_AUTO;
    /** Manual exposure time, automatic iris. */
    public static final int EXPOSURE_MODE_SHUTTER_PRIORITY = UVCControl.UVC_AUTO_EXPOSURE_MODE_SHUTTER_PRIORITY;
    /** Automatic exposure time, manual iris. */
    public static final int EXPOSURE_MODE_APERTURE_PRIORITY = UVCControl.UVC_AUTO_EXPOSURE_MODE_APERTURE_PRIORITY;

    // ---------------------------------------------------------------------------------
    // Bundle keys (package-private for CameraInternal)
    // ---------------------------------------------------------------------------------

    private static final String OPTION_ZOOM = "cameraControl.zoom";
    private static final String OPTION_FOCUS_AUTO = "cameraControl.focusAuto";
    private static final String OPTION_FOCUS_DISTANCE = "cameraControl.focusDistance";
    private static final String OPTION_EXPOSURE_MODE = "cameraControl.exposureMode";
    private static final String OPTION_EXPOSURE_TIME = "cameraControl.exposureTime";
    private static final String OPTION_WHITE_BALANCE_AUTO = "cameraControl.whiteBalanceAuto";
    private static final String OPTION_WHITE_BALANCE_TEMPERATURE = "cameraControl.whiteBalanceTemperature";

    private Bundle mMutableConfig = new Bundle();

    public CameraControlConfig() {
    }

    Bundle getMutableConfig() {
        return mMutableConfig;
    }

    // ---------------------------------------------------------------------------------
    // Zoom
    // ---------------------------------------------------------------------------------

    /**
     * Sets the optical zoom level in absolute device units.
     * The valid range is reported by {@link CameraCharacteristics#getZoomAbsoluteRange()}.
     *
     * @param zoom Absolute zoom value.
     * @return This config for chaining.
     */
    public CameraControlConfig setZoom(int zoom) {
        getMutableConfig().putInt(OPTION_ZOOM, zoom);
        return this;
    }

    /** Returns the zoom value previously set, or 0 if not set. */
    public int getZoom() {
        return getMutableConfig().getInt(OPTION_ZOOM, 0);
    }

    /** Returns {@code true} if a zoom value has been set. */
    public boolean hasZoom() {
        return getMutableConfig().containsKey(OPTION_ZOOM);
    }

    // ---------------------------------------------------------------------------------
    // Focus
    // ---------------------------------------------------------------------------------

    /**
     * Enables or disables hardware auto-focus.
     * Requires {@link CameraCharacteristics#isFocusAutoSupported()} to be {@code true}.
     *
     * @param auto {@code true} to enable auto-focus, {@code false} for manual focus.
     * @return This config for chaining.
     */
    public CameraControlConfig setFocusAuto(boolean auto) {
        getMutableConfig().putBoolean(OPTION_FOCUS_AUTO, auto);
        return this;
    }

    /** Returns the auto-focus setting, or {@code false} if not set. */
    public boolean isFocusAuto() {
        return getMutableConfig().getBoolean(OPTION_FOCUS_AUTO, false);
    }

    /** Returns {@code true} if an auto-focus setting has been configured. */
    public boolean hasFocusAuto() {
        return getMutableConfig().containsKey(OPTION_FOCUS_AUTO);
    }

    /**
     * Sets the manual focus distance in absolute device units.
     * Auto-focus should be disabled ({@link #setFocusAuto(boolean) setFocusAuto(false)})
     * before applying a manual focus distance.
     * The valid range is reported by {@link CameraCharacteristics#getFocusAbsoluteRange()}.
     *
     * @param distance Absolute focus distance value.
     * @return This config for chaining.
     */
    public CameraControlConfig setFocusDistance(int distance) {
        getMutableConfig().putInt(OPTION_FOCUS_DISTANCE, distance);
        return this;
    }

    /** Returns the focus distance previously set, or 0 if not set. */
    public int getFocusDistance() {
        return getMutableConfig().getInt(OPTION_FOCUS_DISTANCE, 0);
    }

    /** Returns {@code true} if a manual focus distance has been configured. */
    public boolean hasFocusDistance() {
        return getMutableConfig().containsKey(OPTION_FOCUS_DISTANCE);
    }

    // ---------------------------------------------------------------------------------
    // Exposure
    // ---------------------------------------------------------------------------------

    /**
     * Sets the auto-exposure mode.
     * Requires {@link CameraCharacteristics#isAutoExposureModeSupported()} to be {@code true}.
     *
     * @param mode One of {@link #EXPOSURE_MODE_MANUAL}, {@link #EXPOSURE_MODE_AUTO},
     *             {@link #EXPOSURE_MODE_SHUTTER_PRIORITY},
     *             {@link #EXPOSURE_MODE_APERTURE_PRIORITY}.
     * @return This config for chaining.
     */
    public CameraControlConfig setExposureMode(@ExposureMode int mode) {
        getMutableConfig().putInt(OPTION_EXPOSURE_MODE, mode);
        return this;
    }

    /**
     * Returns the exposure mode previously set, or
     * {@link #EXPOSURE_MODE_AUTO} if not set.
     */
    @ExposureMode
    public int getExposureMode() {
        return getMutableConfig().getInt(OPTION_EXPOSURE_MODE, EXPOSURE_MODE_AUTO);
    }

    /** Returns {@code true} if an exposure mode has been configured. */
    public boolean hasExposureMode() {
        return getMutableConfig().containsKey(OPTION_EXPOSURE_MODE);
    }

    /**
     * Sets the absolute exposure time.
     * Requires {@link CameraCharacteristics#isExposureTimeAbsoluteSupported()} to be
     * {@code true}. The exposure mode should be set to
     * {@link #EXPOSURE_MODE_MANUAL} or {@link #EXPOSURE_MODE_SHUTTER_PRIORITY} first.
     * The valid range is reported by
     * {@link CameraCharacteristics#getExposureTimeAbsoluteRange()}.
     *
     * @param time Exposure time in units of 100 µs (e.g. 100 = 10 ms).
     * @return This config for chaining.
     */
    public CameraControlConfig setExposureTime(int time) {
        getMutableConfig().putInt(OPTION_EXPOSURE_TIME, time);
        return this;
    }

    /** Returns the exposure time previously set, or 0 if not set. */
    public int getExposureTime() {
        return getMutableConfig().getInt(OPTION_EXPOSURE_TIME, 0);
    }

    /** Returns {@code true} if an exposure time has been configured. */
    public boolean hasExposureTime() {
        return getMutableConfig().containsKey(OPTION_EXPOSURE_TIME);
    }

    // ---------------------------------------------------------------------------------
    // White Balance
    // ---------------------------------------------------------------------------------

    /**
     * Enables or disables automatic white balance.
     * Requires {@link CameraCharacteristics#isWhiteBalanceAutoSupported()} to be {@code true}.
     *
     * @param auto {@code true} to enable auto white balance, {@code false} for manual.
     * @return This config for chaining.
     */
    public CameraControlConfig setWhiteBalanceAuto(boolean auto) {
        getMutableConfig().putBoolean(OPTION_WHITE_BALANCE_AUTO, auto);
        return this;
    }

    /** Returns the auto white balance setting, or {@code false} if not set. */
    public boolean isWhiteBalanceAuto() {
        return getMutableConfig().getBoolean(OPTION_WHITE_BALANCE_AUTO, false);
    }

    /** Returns {@code true} if an auto white balance setting has been configured. */
    public boolean hasWhiteBalanceAuto() {
        return getMutableConfig().containsKey(OPTION_WHITE_BALANCE_AUTO);
    }

    /**
     * Sets the white balance color temperature.
     * Auto white balance should be disabled first
     * ({@link #setWhiteBalanceAuto(boolean) setWhiteBalanceAuto(false)}).
     * The valid range is reported by {@link CameraCharacteristics#getWhiteBalanceRange()}.
     *
     * @param temperature Color temperature in Kelvin.
     * @return This config for chaining.
     */
    public CameraControlConfig setWhiteBalanceTemperature(int temperature) {
        getMutableConfig().putInt(OPTION_WHITE_BALANCE_TEMPERATURE, temperature);
        return this;
    }

    /** Returns the white balance temperature previously set, or 0 if not set. */
    public int getWhiteBalanceTemperature() {
        return getMutableConfig().getInt(OPTION_WHITE_BALANCE_TEMPERATURE, 0);
    }

    /** Returns {@code true} if a white balance temperature has been configured. */
    public boolean hasWhiteBalanceTemperature() {
        return getMutableConfig().containsKey(OPTION_WHITE_BALANCE_TEMPERATURE);
    }

    @NonNull
    @Override
    protected Object clone() {
        try {
            CameraControlConfig obj = (CameraControlConfig) super.clone();
            obj.mMutableConfig = (Bundle) mMutableConfig.clone();
            return obj;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("CameraControlConfig should be cloneable", e);
        }
    }
}
