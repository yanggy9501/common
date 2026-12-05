package com.freeing.common.pipeline;

/**
 * 执行顺序：
 * beforeProcess() --> doProcess() --> process()
 */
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

    /**
     * @param ctx context: handler 的包装
     * @param msg 消息数据
     * @throws Exception
     */
    void doProcess(ProcessHandlerContext ctx, Object msg) throws Exception;

    /**
     * 异常时执行，厨房吃掉异常
     * @param ctx
     * @param cause
     */
    void exceptionCaught(ProcessHandlerContext ctx, Throwable cause);
}
