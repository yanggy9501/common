package com.freeing.common.pipeline;

import java.util.Map;

public interface ProcessHandlerContext extends ProcessInboundInvoker {

    String name();

    /**
     * get handler
     * @return
     */
    ProcessHandler handler();

    @Override
    ProcessHandlerContext fireDoProcess(Object msg);

    ProcessPipeline pipeline();

    void attach(Map map);

    Map getAttach();
}
