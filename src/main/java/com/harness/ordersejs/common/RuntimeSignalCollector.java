package com.harness.ordersejs.common;

import com.sun.management.OperatingSystemMXBean;
import org.springframework.stereotype.Component;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.ThreadMXBean;
import java.util.HashMap;
import java.util.Map;

@Component
public class RuntimeSignalCollector {

    public Map<String, Object> collect() {
        Map<String, Object> signals = new HashMap<>();

        MemoryMXBean memoryMXBean = ManagementFactory.getMemoryMXBean();
        ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        OperatingSystemMXBean os =
                (OperatingSystemMXBean) ManagementFactory.getOperatingSystemMXBean();

        signals.put("heapUsedMB",
                memoryMXBean.getHeapMemoryUsage().getUsed() / (1024 * 1024));

        signals.put("heapMaxMB",
                memoryMXBean.getHeapMemoryUsage().getMax() / (1024 * 1024));

        signals.put("threadCount", threadMXBean.getThreadCount());
        signals.put("blockedThreads", threadMXBean.getThreadInfo(
                threadMXBean.getAllThreadIds())
                .length);

        signals.put("cpuLoad", os.getProcessCpuLoad());

        return signals;
    }
}

