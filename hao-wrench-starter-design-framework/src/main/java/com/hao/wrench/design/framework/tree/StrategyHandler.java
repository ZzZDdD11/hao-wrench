package com.hao.wrench.design.framework.tree;

public interface StrategyHandler<T, D, R> {

    StrategyHandler DEFAULT = (T, D) -> null;
    /**
     * 执行业务逻辑
     * @param requesetParameter
     * @param dynamicContext
     * @return
     * @throws Exception
     */
    R apply(T requesetParameter, D dynamicContext) throws Exception;
}
