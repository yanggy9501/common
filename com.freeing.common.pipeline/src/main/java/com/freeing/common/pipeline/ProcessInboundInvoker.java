package com.freeing.common.pipeline;

public interface ProcessInboundInvoker {
    ProcessInboundInvoker fireDoProcess(Object msg);
}
