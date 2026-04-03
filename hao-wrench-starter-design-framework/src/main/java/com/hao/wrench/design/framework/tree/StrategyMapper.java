package com.hao.wrench.design.framework.tree;

public interface StrategyMapper<T, D, R> {
    /**
     * 获取执行策略
     * @param requestParameter
     * @param dynamicContext
     * @return
     * @throws Exception
     */
    StrategyHandler<T, D, R> get(T requestParameter, D dynamicContext) throws Exception;
}
