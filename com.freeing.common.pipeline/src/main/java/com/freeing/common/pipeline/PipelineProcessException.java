package com.freeing.common.pipeline;


/**
 * <p>
 * 修饰为：default。外部不可访问
 * </p>
 **/
class PipelineProcessException extends RuntimeException {

    public PipelineProcessException(Throwable cause) {
        super(cause);
    }

    public PipelineProcessException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
