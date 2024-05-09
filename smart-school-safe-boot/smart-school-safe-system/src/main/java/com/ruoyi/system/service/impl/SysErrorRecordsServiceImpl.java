package com.ruoyi.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.github.yulichang.base.MPJBaseServiceImpl;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.SysErrorRecords;
import com.ruoyi.system.mapper.SysErrorRecordsMapper;
import com.ruoyi.system.service.ISysErrorRecordsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;

/**
 * 异常记录Service业务层处理
 * 
 * @author sunzx
 * @date 2024-05-07
 */
@Service
public class SysErrorRecordsServiceImpl extends MPJBaseServiceImpl<SysErrorRecordsMapper, SysErrorRecords> implements ISysErrorRecordsService
{
    @Resource
    private SysErrorRecordsMapper sysErrorRecordsMapper;


    /**
     * 查询异常记录
     * 
     * @param id 异常记录主键
     * @return 异常记录
     */
    @Override
    public SysErrorRecords selectSysErrorRecordsById(String id)
    {
        return getById(id);
    }

    /**
     * 查询异常记录列表
     * 
     * @param sysErrorRecords 异常记录
     * @return 异常记录
     */
    @Override
    public List<SysErrorRecords> selectSysErrorRecordsList(SysErrorRecords sysErrorRecords)
    {
        LambdaQueryWrapper<SysErrorRecords> selectSysErrorRecordsList = new LambdaQueryWrapper<SysErrorRecords>()
                .eq(sysErrorRecords.getAreaId() != null, SysErrorRecords::getAreaId, sysErrorRecords.getAreaId())
                .eq(sysErrorRecords.getUserId() != null, SysErrorRecords::getUserId, sysErrorRecords.getUserId())
                .like(StringUtils.isNotBlank(sysErrorRecords.getLocation()), SysErrorRecords::getLocation, sysErrorRecords.getLocation())
                .like(StringUtils.isNotBlank(sysErrorRecords.getTitle()), SysErrorRecords::getTitle, sysErrorRecords.getTitle())
                .like(StringUtils.isNotBlank(sysErrorRecords.getCreateBy()), SysErrorRecords::getCreateBy, sysErrorRecords.getCreateBy())
                .like(StringUtils.isNotBlank(sysErrorRecords.getUpdateBy()), SysErrorRecords::getUpdateBy, sysErrorRecords.getUpdateBy());

        return list(selectSysErrorRecordsList);
    }

    /**
     * 新增异常记录
     * 
     * @param sysErrorRecords 异常记录
     * @return 结果
     */
    @Override
    public boolean insertSysErrorRecords(SysErrorRecords sysErrorRecords)
    {
        return save(sysErrorRecords);
    }

    /**
     * 修改异常记录
     * 
     * @param sysErrorRecords 异常记录
     * @return 结果
     */
    @Override
    public boolean updateSysErrorRecords(SysErrorRecords sysErrorRecords)
    {
        return updateById(sysErrorRecords);
    }

    /**
     * 批量删除异常记录
     * 
     * @param ids 需要删除的异常记录主键
     * @return 结果
     */
    @Override
    public boolean deleteSysErrorRecordsByIds(String[] ids)
    {
        return removeBatchByIds(Arrays.asList(ids));
    }

    /**
     * 删除异常记录信息
     * 
     * @param id 异常记录主键
     * @return 结果
     */
    @Override
    public boolean deleteSysErrorRecordsById(String id)
    {
        return removeById(id);
    }
}
