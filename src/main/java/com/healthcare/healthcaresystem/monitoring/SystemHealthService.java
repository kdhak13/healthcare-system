package com.healthcare.healthcaresystem.monitoring;

import org.springframework.stereotype.Service;
import java.lang.management.ManagementFactory;   // ✅ correct import
import com.sun.management.OperatingSystemMXBean; // ✅ needed for CPU

@Service
public class SystemHealthService {

    public double getCpuLoad() {
        OperatingSystemMXBean osBean =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        return osBean.getCpuLoad(); // better than getSystemLoadAverage()
    }

    public long getFreeMemory() {
        return Runtime.getRuntime().freeMemory();
    }

    public long getTotalMemory() {
        return Runtime.getRuntime().totalMemory();
    }
}