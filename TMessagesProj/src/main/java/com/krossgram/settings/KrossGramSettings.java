package com.krossgram.settings;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

import tw.nekomimi.nekogram.settings.BaseNekoSettingsActivity;
import tw.nekomimi.nekogram.settings.NekoAboutActivity;
import tw.nekomimi.nekogram.settings.NekoSettingsActivity;
import tw.nekomimi.nekogram.settings.NekoTranslatorSettingsActivity;

/** Main, isolated entry point for all KrossGram customization. */
public class KrossGramSettings extends BaseNekoSettingsActivity {

    private int appearanceRow;
    private int chatFeaturesRow;
    private int privacyRow;
    private int translatorRow;
    private int debugRow;
    private int categoriesInfoRow;
    private int advancedRow;
    private int aboutRow;

    @Override
    protected void updateRows() {
        super.updateRows();
        appearanceRow = addRow();
        chatFeaturesRow = addRow();
        privacyRow = addRow();
        translatorRow = addRow();
        debugRow = addRow();
        categoriesInfoRow = addRow();
        advancedRow = addRow();
        aboutRow = addRow();
    }

    @Override
    protected String getActionBarTitle() {
        return getString(R.string.KrossGramSettings);
    }

    @Override
    protected void onItemClick(View view, int position, float x, float y) {
        if (position == appearanceRow) {
            presentFragment(new KrossGramAppearance());
        } else if (position == chatFeaturesRow) {
            presentFragment(new KrossGramChatFeatures());
        } else if (position == privacyRow) {
            presentFragment(new KrossGramPrivacy());
        } else if (position == translatorRow) {
            presentFragment(new NekoTranslatorSettingsActivity());
        } else if (position == debugRow) {
            presentFragment(new KrossGramDebug());
        } else if (position == advancedRow) {
            presentFragment(new NekoSettingsActivity());
        } else if (position == aboutRow) {
            presentFragment(new NekoAboutActivity());
        }
    }

    @Override
    protected BaseListAdapter createAdapter(Context context) {
        return new ListAdapter(context);
    }

    private class ListAdapter extends BaseListAdapter {

        private ListAdapter(Context context) {
            super(context);
        }

        @Override
        public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position, boolean partial) {
            if (holder.getItemViewType() == TYPE_TEXT) {
                TextCell cell = (TextCell) holder.itemView;
                if (position == appearanceRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramAppearance), R.drawable.msg_theme, true);
                } else if (position == chatFeaturesRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramChatFeatures), R.drawable.msg_discussion, true);
                } else if (position == privacyRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramPrivacy), R.drawable.msg_permissions, true);
                } else if (position == translatorRow) {
                    cell.setTextAndIcon(getString(R.string.TranslatorSettings), R.drawable.ic_translate, true);
                } else if (position == debugRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramDebug), R.drawable.msg_fave, true);
                } else if (position == advancedRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramAdvancedSettings), R.drawable.msg_settings, true);
                } else if (position == aboutRow) {
                    cell.setTextAndIcon(getString(R.string.About), R.drawable.msg_info, true);
                }
            } else if (holder.getItemViewType() == TYPE_INFO_PRIVACY) {
                TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                cell.setBackground(Theme.getThemedDrawable(
                        mContext,
                        R.drawable.greydivider,
                        Theme.key_windowBackgroundGrayShadow
                ));
                cell.setText(getString(R.string.KrossGramArchitectureInfo));
            }
        }

        @Override
        public int getItemViewType(int position) {
            return position == categoriesInfoRow ? TYPE_INFO_PRIVACY : TYPE_TEXT;
        }
    }
}
