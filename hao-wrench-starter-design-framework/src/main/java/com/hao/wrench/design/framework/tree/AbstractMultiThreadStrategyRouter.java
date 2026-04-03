package com.hao.wrench.design.framework.tree;

/**
 * 异步资源加载策略
 * @param <T>
 * @param <D>
 * @param <R>
 */
public abstract class AbstractMultiThreadStrategyRouter<T, D, R>implements StrategyMapper<T, D, R>, StrategyHandler<T, D, R> {

    protected StrategyHandler<T, D, R> defaultStrategyHandler = StrategyHandler.DEFAULT;

    public R router(T requestParameter, D dynamicContext) throws Exception {
        StrategyHandler<T, D, R> strategyHandler = get(requestParameter, dynamicContext);
        if (null != strategyHandler) return strategyHandler.apply(requestParameter, dynamicContext);
        return defaultStrategyHandler.apply(requestParameter, dynamicContext);
    }

    @Override
    public R apply(T requesetParameter, D dynamicContext) throws Exception {
        // 异步数据加载
        multiThread(requesetParameter, dynamicContext);
        // 业务流程执行
        return doApply(requesetParameter, dynamicContext);
    }

    protected abstract void multiThread(T requetParameter, D dynamicContext) throws Exception;

    protected abstract R doApply(T requetParameter, D dynamicContext) throws Exception;
}
