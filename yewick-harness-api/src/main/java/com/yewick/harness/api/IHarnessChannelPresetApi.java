package com.yewick.harness.api;

import com.yewick.harness.api.dto.ChannelPresetResponseDTO;
import com.yewick.harness.api.response.Response;
import java.util.List;

/**
 * 渠道模板查询 API。
 * <p>返回内置渠道模板注册表，供前端做渠道选择与快捷填充；数据只读不落库。</p>
 *
 * @author yewick
 * @website yewick@outlook.com
 */
public interface IHarnessChannelPresetApi {

    /**
     * 查询全部渠道模板。
     *
     * @return 模板列表
     */
    Response<List<ChannelPresetResponseDTO>> listPresets();
}
