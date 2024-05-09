package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysBanners;
import com.ruoyi.system.mapper.SysBannersMapper;
import com.ruoyi.system.service.ISysBannersService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * 轮播图Service业务层处理
 * 
 * @author sunzx
 * @date 2024-05-07
 */
@Service
public class SysBannersServiceImpl extends MPJBaseServiceImpl<SysBannersMapper, SysBanners> implements ISysBannersService
{
    @Resource
    private SysBannersMapper sysBannersMapper;


    /**
     * 查询轮播图
     * 
     * @param id 轮播图主键
     * @return 轮播图
     */
    @Override
    public SysBanners selectSysBannersById(Long id)
    {
        return getById(id);
    }

    /**
     * 查询轮播图列表
     * 
     * @param sysBanners 轮播图
     * @return 轮播图
     */
    @Override
    public List<SysBanners> selectSysBannersList(SysBanners sysBanners)
    {
        LambdaQueryWrapper<SysBanners> selectSysBannersList = new LambdaQueryWrapper<SysBanners>()
                .eq(StringUtils.isNotBlank(sysBanners.getTitle()), SysBanners::getTitle, sysBanners.getTitle());

        return list(selectSysBannersList);
    }

    /**
     * 新增轮播图
     * 
     * @param sysBanners 轮播图
     * @return 结果
     */
    @Override
    public boolean insertSysBanners(SysBanners sysBanners)
    {
        return save(sysBanners);
    }

    /**
     * 修改轮播图
     * 
     * @param sysBanners 轮播图
     * @return 结果
     */
    @Override
    public boolean updateSysBanners(SysBanners sysBanners)
    {
        return updateById(sysBanners);
    }

    /**
     * 批量删除轮播图
     * 
     * @param ids 需要删除的轮播图主键
     * @return 结果
     */
    @Override
    public boolean deleteSysBannersByIds(Long[] ids)
    {
        return removeBatchByIds(Arrays.asList(ids));
    }

    /**
     * 删除轮播图信息
     * 
     * @param id 轮播图主键
     * @return 结果
     */
    @Override
    public boolean deleteSysBannersById(Long id)
    {
        return removeById(id);
    }
}
