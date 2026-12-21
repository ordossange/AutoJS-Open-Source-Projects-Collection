package org.shanling.richauto.ui.filechooser;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;

import org.shanling.richauto.core.ui.widget.JsCheckBox;
import org.shanling.richauto.model.explorer.ExplorerItem;
import org.shanling.richauto.pio.PFile;
import org.shanling.richauto.pio.PFiles;
import org.shanling.richauto.theme.ThemeColorHelper;
import org.shanling.richauto.ui.explorer.ExplorerViewHelper;
import org.shanling.richauto.ui.widget.BindableViewHolder;
import org.shanling.richauto.util.ColorUtils;
import org.shanling.richauto.R;
import org.shanling.richauto.databinding.ExplorerFirstCharIconBinding;
import org.shanling.richauto.databinding.FileChooseListFileBinding;

class ExplorerItemViewHolder extends BindableViewHolder<Object> {

    private final FileChooseListView fileChooseListView;
    @NonNull
    private final ExplorerFirstCharIconBinding firstCharIconBinding;

    @NonNull
    private final FileChooseListFileBinding listFileBinding;

    private ExplorerItem mExplorerItem;

    ExplorerItemViewHolder(FileChooseListView fileChooseListView, View itemView) {
        super(itemView);
        this.fileChooseListView = fileChooseListView;
        firstCharIconBinding = ExplorerFirstCharIconBinding.bind(itemView);
        listFileBinding = FileChooseListFileBinding.bind(itemView);
    }

    @Override
    public void bind(Object item, int position) {
        if (!(item instanceof ExplorerItem explorerItem)) return;
        mExplorerItem = explorerItem;

        Context context = fileChooseListView.getContext();
        JsCheckBox checkbox = listFileBinding.checkbox;

        int itemBackgroundDarkColor = context.getColor(R.color.item_background_dark);
        int itemIconThemeColorForContrast = ColorUtils.adjustThemeColorForContrast(itemBackgroundDarkColor, 1.15);

        ThemeColorHelper.setThemeColorPrimary(checkbox, itemBackgroundDarkColor);

        listFileBinding.name.setText(ExplorerViewHelper.getDisplayName(context, explorerItem));
        listFileBinding.item.setOnClickListener(view -> checkbox.toggle());
        checkbox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (checkbox.isChecked()) {
                fileChooseListView.check(mExplorerItem.toScriptFile(), getAdapterPosition());
            } else {
                fileChooseListView.getSelectedFiles().remove(mExplorerItem.toScriptFile());
            }
        });
        listFileBinding.scriptFileSize.setText(PFiles.getHumanReadableSize(explorerItem.getSize()));
        listFileBinding.scriptFileDate.setText(PFile.getFullDateString(explorerItem.lastModified()));

        switch (explorerItem.getType()) {
            case JAVASCRIPT, AUTO -> firstCharIconBinding.firstChar
                    .setIconTextColorByThemeColorLuminance()
                    .setStrokeColor(itemIconThemeColorForContrast)
                    .setFillColor(itemIconThemeColorForContrast);
            default -> firstCharIconBinding.firstChar
                    .setIconTextColorDayNight()
                    .setStrokeColorDayNight()
                    .setFillTransparent();
        }

        firstCharIconBinding.firstChar.setIcon(ExplorerViewHelper.getIcon(explorerItem));

        checkbox.setChecked(fileChooseListView.getSelectedFiles().containsKey(mExplorerItem.toScriptFile()), false);
    }

}
