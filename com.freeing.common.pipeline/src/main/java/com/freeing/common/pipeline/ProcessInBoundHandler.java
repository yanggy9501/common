package com.freeing.common.pipeline;

public interface ProcessInBoundHandler extends ProcessHandler {

    /**
     * before call Process
     *
     * @param ctx
     * @param msg
     * @return
     * @throws Exception
     */
    Object beforeProcess(ProcessHandlerContext ctx, Object msg) throws Exception;

    void process(ProcessHandlerContext ctx, Object msg) throws Exception;

    void doProcess(ProcessHandlerContext ctx, Object msg) throws Exception;

    void exceptionCaught(ProcessHandlerContext ctx, Throwable cause);
}
