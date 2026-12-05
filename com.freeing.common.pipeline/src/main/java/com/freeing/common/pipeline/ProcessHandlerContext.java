package com.freeing.common.pipeline;

import java.util.Map;

public interface ProcessHandlerContext extends ProcessInboundInvoker {

    String name();

    /**
     * get handler
     * @return
     */
    ProcessHandler handler();

    /**
     * 执行下一个 handler
     * @param msg 消息
     * @return
     */
    @Override
    ProcessHandlerContext fireDoProcess(Object msg);

    ProcessPipeline pipeline();

    void attach(Map map);

    Map getAttach();
}
