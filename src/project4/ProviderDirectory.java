// author: William Woodall

package project4;

import java.util.ArrayList;
import java.util.List;

public class ProviderDirectory {

    private static List<Service> services;

    static {
        services = new ArrayList<>();

        // Creating instances of the Service class for each service
        Service aerobicsExercise = new Service(30.00f, "Aerobics Exercise", 883948);
        Service dietitianSession = new Service(20.00f, "Dietitian Session", 598470);
        Service generalCheckUp = new Service(10.00f, "General Check-Up", 123456);
        Service groupTherapy = new Service(100.00f, "Group Therapy", 440668);

        // Adding services to the ProviderDirectory
        services.add(aerobicsExercise);
        services.add(dietitianSession);
        services.add(generalCheckUp);
        services.add(groupTherapy);
    }

    public static List<Service> getServices() {
        return services;
    }
    
    public static Service findService(int serviceCode) {
        for (Service service : getServices()) {
            if (service.getCode() == serviceCode) {
                return service;
            }
        }
        return null;
    }

}