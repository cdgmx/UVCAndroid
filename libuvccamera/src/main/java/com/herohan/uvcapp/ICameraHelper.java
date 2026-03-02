package com.herohan.uvcapp;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.widget.Toast;

import com.serenegiant.usb.Format;
import com.serenegiant.usb.IButtonCallback;
import com.serenegiant.usb.IFrameCallback;
import com.serenegiant.usb.Size;
import com.serenegiant.usb.UVCControl;
import com.serenegiant.usb.UVCParam;
import com.serenegiant.utils.UVCUtils;
import com.serenegiant.uvccamera.R;

import java.util.List;

public interface ICameraHelper {

    void setStateCallback(StateCallback callback);

    List<UsbDevice> getDeviceList();

    void selectDevice(UsbDevice device);

    List<Format> getSupportedFormatList();

    List<Size> getSupportedSizeList();

    Size getPreviewSize();

    void setPreviewSize(Size size);

    void addSurface(Object surface, boolean isRecordable);

    void removeSurface(Object surface);

    void setButtonCallback(IButtonCallback callback);

    void setFrameCallback(IFrameCallback callback, int pixelFormat);

    void openCamera();

    void openCamera(Size size);

    void openCamera(UVCParam param);

    void closeCamera();

    void startPreview();

    void stopPreview();

    UVCControl getUVCControl();

    void takePicture(ImageCapture.OutputFileOptions options,
                     ImageCapture.OnImageCaptureCallback callback);

    boolean isRecording();

    void startRecording(VideoCapture.OutputFileOptions options,
                        VideoCapture.OnVideoCaptureCallback callback);

    void stopRecording();

    boolean isCameraOpened();

    void release();

    void releaseAll();

    /**
     * Returns the current preview settings for this Camera.
     * If modifications are made to the returned Config, they must be passed
     * to {@link #setPreviewConfig(CameraPreviewConfig)} to take effect.
     */
    CameraPreviewConfig getPreviewConfig();

    /**
     * Changes the preview  settings for this Camera.
     *
     * @param config the Parameters to use for this Camera
     */
    void setPreviewConfig(CameraPreviewConfig config);

    /**
     * Returns the current ImageCapture settings for this Camera.
     * If modifications are made to the returned Config, they must be passed
     * to {@link #setImageCaptureConfig(ImageCaptureConfig)} to take effect.
     */
    ImageCaptureConfig getImageCaptureConfig();

    /**
     * Changes the ImageCapture settings for this Camera.
     *
     * @param config the Parameters to use for this Camera
     */
    void setImageCaptureConfig(ImageCaptureConfig config);

    /**
     * Returns the current VideoCapture settings for this Camera.
     * If modifications are made to the returned Config, they must be passed
     * to {@link #setVideoCaptureConfig(VideoCaptureConfig)} to take effect.
     */
    VideoCaptureConfig getVideoCaptureConfig();

    /**
     * Changes the VideoCapture settings for this Camera.
     *
     * @param config the Parameters to use for this Camera
     */
    void setVideoCaptureConfig(VideoCaptureConfig config);

    /**
     * Returns a snapshot of the camera's static capabilities (supported controls and their
     * valid ranges) for the currently selected device.
     *
     * <p>Returns {@code null} if the camera has not been opened yet. The same information
     * is also delivered asynchronously via
     * {@link StateCallback#onCameraCharacteristicsAvailable(android.hardware.usb.UsbDevice,
     * CameraCharacteristics)}.
     */
    CameraCharacteristics getCameraCharacteristics();

    /**
     * Returns the current Camera2-like control configuration.
     * If modifications are made to the returned config, they must be passed to
     * {@link #setCameraControlConfig(CameraControlConfig)} to take effect.
     */
    CameraControlConfig getCameraControlConfig();

    /**
     * Applies a {@link CameraControlConfig} to the camera.
     *
     * <p>Only properties that have been explicitly set on the config object will be
     * forwarded to the device; un-set properties are left unchanged. Zoom, focus,
     * exposure, and white balance can all be controlled through this single call.
     *
     * @param config The control settings to apply.
     */
    void setCameraControlConfig(CameraControlConfig config);

    interface StateCallback {
        void onAttach(UsbDevice device);

        void onDeviceOpen(UsbDevice device, boolean isFirstOpen);

        void onCameraOpen(UsbDevice device);

        void onCameraClose(UsbDevice device);

        void onDeviceClose(UsbDevice device);

        void onDetach(UsbDevice device);

        void onCancel(UsbDevice device);

        /**
         * Called after the camera opens and its capability descriptor has been read.
         *
         * <p>Use the provided {@link CameraCharacteristics} to determine which controls
         * (zoom, focus, exposure, white balance, etc.) are supported by this device and
         * their valid value ranges before building a {@link CameraControlConfig}.
         *
         * <p>This callback is invoked on the main thread, immediately after
         * {@link #onCameraOpen(UsbDevice)}.
         *
         * @param device          The USB device that was opened.
         * @param characteristics The static capabilities of the opened camera.
         */
        default void onCameraCharacteristicsAvailable(UsbDevice device,
                CameraCharacteristics characteristics) {
        }

        default void onError(UsbDevice device, CameraException e) {
            // show tip according to error
            Context context = UVCUtils.getApplication();
            String tip = e.getCode() == CameraException.CAMERA_OPEN_ERROR_BUSY ?
                    context.getString(R.string.error_busy_need_replug) :
                    context.getString(R.string.error_unknown_need_replug);
            Toast.makeText(context, tip, Toast.LENGTH_SHORT).show();
        }
    }
}