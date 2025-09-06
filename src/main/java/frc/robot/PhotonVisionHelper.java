package frc.robot;

import org.photonvision.PhotonCamera;
import org.photonvision.targeting.PhotonPipelineResult;
import org.photonvision.targeting.PhotonTrackedTarget;
import edu.wpi.first.math.geometry.Transform3d;

import java.util.List;

public class PhotonVisionHelper {
    private final PhotonCamera camera;
    private PhotonPipelineResult lastResult = null;
    private PhotonTrackedTarget lastTarget = null;

    public PhotonVisionHelper(String cameraName) {
        this.camera = new PhotonCamera(cameraName);
    }

    public void update() {
        List<PhotonPipelineResult> results = camera.getAllUnreadResults();
        if (!results.isEmpty()) {
            lastResult = results.get(results.size() - 1);
            lastTarget = lastResult.getBestTarget();
        } else {
            lastResult = null;
            lastTarget = null;
        }
    }

    public boolean hasTarget() {
        return lastTarget != null;
    }

    public double getTx() {
        return lastTarget != null ? lastTarget.getYaw() : Double.NaN;
    }

    public double getTy() {
        return lastTarget != null ? lastTarget.getPitch() : Double.NaN;
    }

    public double getX() {
        return lastTarget != null ? lastTarget.getBestCameraToTarget().getTranslation().getX() : Double.NaN;
    }

    public double getY() {
        return lastTarget != null ? lastTarget.getBestCameraToTarget().getTranslation().getY() : Double.NaN;
    }

    public double getZ() {
        return lastTarget != null ? lastTarget.getBestCameraToTarget().getTranslation().getZ() : Double.NaN;
    }

    public double getYaw() {
        return lastTarget != null ? lastTarget.getYaw() : Double.NaN;
    }

    public double getPitch() {
        return lastTarget != null ? lastTarget.getPitch() : Double.NaN;
    }

    public Transform3d getPose3d() {
        return lastTarget != null ? lastTarget.getBestCameraToTarget() : null;
    }

    public void setDriverMode(boolean driverMode) {
        camera.setDriverMode(driverMode);
    }

    public void setPipeline(int index) {
        camera.setPipelineIndex(index);
    }
}
