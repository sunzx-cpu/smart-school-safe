package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysArea;
import com.ruoyi.system.mapper.SysAreaMapper;
import com.ruoyi.system.service.ISysAreaService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * 区域Service业务层处理
 * 
 * @author sunzx
 * @date 2024-05-07
 */
@Service
public class SysAreaServiceImpl extends MPJBaseServiceImpl<SysAreaMapper, SysArea> implements ISysAreaService
{
    @Resource
    private SysAreaMapper sysAreaMapper;


    /**
     * 查询区域
     * 
     * @param id 区域主键
     * @return 区域
     */
    @Override
    public SysArea selectSysAreaById(Long id)
    {
        return getById(id);
    }

    /**
     * 查询区域列表
     * 
     * @param sysArea 区域
     * @return 区域
     */
    @Override
    public List<SysArea> selectSysAreaList(SysArea sysArea)
    {
        LambdaQueryWrapper<SysArea> selectSysAreaList = new LambdaQueryWrapper<SysArea>()
                .like(StringUtils.isNotBlank(sysArea.getName()), SysArea::getName, sysArea.getName())
                .eq(StringUtils.isNotBlank(sysArea.getLongitude()), SysArea::getLongitude, sysArea.getLongitude())
                .eq(StringUtils.isNotBlank(sysArea.getLatitude()), SysArea::getLatitude, sysArea.getLatitude())
                .like(StringUtils.isNotBlank(sysArea.getAddress()), SysArea::getAddress, sysArea.getAddress())
                .like(StringUtils.isNotBlank(sysArea.getCreateBy()), SysArea::getCreateBy, sysArea.getCreateBy())
                .like(StringUtils.isNotBlank(sysArea.getUpdateBy()), SysArea::getUpdateBy, sysArea.getUpdateBy());

        return list(selectSysAreaList);
    }

    /**
     * 新增区域
     * 
     * @param sysArea 区域
     * @return 结果
     */
    @Override
    public boolean insertSysArea(SysArea sysArea)
    {
        return save(sysArea);
    }

    /**
     * 修改区域
     * 
     * @param sysArea 区域
     * @return 结果
     */
    @Override
    public boolean updateSysArea(SysArea sysArea)
    {
        return updateById(sysArea);
    }

    /**
     * 批量删除区域
     * 
     * @param ids 需要删除的区域主键
     * @return 结果
     */
    @Override
    public boolean deleteSysAreaByIds(String[] ids)
    {
        return removeBatchByIds(Arrays.asList(ids));
    }

    /**
     * 删除区域信息
     * 
     * @param id 区域主键
     * @return 结果
     */
    @Override
    public boolean deleteSysAreaById(String id)
    {
        return removeById(id);
    }
}
