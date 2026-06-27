package org.dromara.demo.listener;

import cn.hutool.core.util.NumberUtil;
import cn.idev.excel.context.AnalysisContext;
import org.dromara.common.core.utils.ValidatorUtils;
import org.dromara.common.core.validate.AddGroup;
import org.dromara.common.core.validate.EditGroup;
import org.dromara.common.excel.core.DefaultExcelListener;
import org.dromara.common.excel.core.DropDownOptions;
import org.dromara.demo.domain.vo.ExportDemoVo;

import java.util.List;

/**
 * Excel甯︿笅鎷夋鐨勮В鏋愬鐞嗗櫒
 *
 * @author Emil.Zhang
 */
public class ExportDemoListener extends DefaultExcelListener<ExportDemoVo> {

    public ExportDemoListener() {
        // 鏄剧ず浣跨敤鏋勯€犲嚱鏁帮紝鍚﹀垯灏嗗鑷寸┖鎸囬拡
        super(true);
    }

    @Override
    public void invoke(ExportDemoVo data, AnalysisContext context) {
        // 鍏堟牎楠屽繀濉?
        ValidatorUtils.validate(data, AddGroup.class);

        // 澶勭悊绾ц仈涓嬫媺鐨勯儴鍒?
        String province = data.getProvince();
        String city = data.getCity();
        String area = data.getArea();
        // 鏈鐢ㄦ埛閫夋嫨鐨勭渷
        List<String> thisRowSelectedProvinceOption = DropDownOptions.analyzeOptionValue(province);
        if (thisRowSelectedProvinceOption.size() == 2) {
            String provinceIdStr = thisRowSelectedProvinceOption.get(1);
            if (NumberUtil.isNumber(provinceIdStr)) {
                // 涓ユ牸瑕佹眰鏁版嵁鐨勮瘽鍙互鍦ㄨ繖閲屽仛涓庢暟鎹簱鐩稿叧鐨勫垽鏂?
                // 渚嬪鍒ゆ柇鐪佷俊鎭槸鍚﹀湪鏁版嵁搴撲腑瀛樺湪绛夛紝寤鸿缁撳悎RedisCache鍋氱紦瀛?0s锛屽噺灏戞暟鎹簱璋冪敤
                data.setProvinceId(Integer.parseInt(provinceIdStr));
            }
        }
        // 鏈鐢ㄦ埛閫夋嫨鐨勫競
        List<String> thisRowSelectedCityOption = DropDownOptions.analyzeOptionValue(city);
        if (thisRowSelectedCityOption.size() == 2) {
            String cityIdStr = thisRowSelectedCityOption.get(1);
            if (NumberUtil.isNumber(cityIdStr)) {
                data.setCityId(Integer.parseInt(cityIdStr));
            }
        }
        // 鏈鐢ㄦ埛閫夋嫨鐨勫幙
        List<String> thisRowSelectedAreaOption = DropDownOptions.analyzeOptionValue(area);
        if (thisRowSelectedAreaOption.size() == 2) {
            String areaIdStr = thisRowSelectedAreaOption.get(1);
            if (NumberUtil.isNumber(areaIdStr)) {
                data.setAreaId(Integer.parseInt(areaIdStr));
            }
        }

        // 澶勭悊瀹屾瘯浠ュ悗鍒ゆ柇鏄惁绗﹀悎瑙勫垯
        ValidatorUtils.validate(data, EditGroup.class);

        // 娣诲姞鍒板鐞嗙粨鏋滀腑
        getExcelResult().getList().add(data);
    }
}
