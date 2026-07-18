package com.krossgram.settings;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

import tw.nekomimi.nekogram.settings.BaseNekoSettingsActivity;
import tw.nekomimi.nekogram.settings.NekoExperimentalSettingsActivity;

/** Experimental KrossGram gates; every new flag defaults to disabled. */
public class KrossGramDebug extends BaseNekoSettingsActivity {

    private int experimentalFlagRow;
    private int advancedExperimentsRow;
    private int experimentalInfoRow;

    @Override
    protected void updateRows() {
        super.updateRows();
        experimentalFlagRow = addRow();
        advancedExperimentsRow = addRow();
        experimentalInfoRow = addRow();
    }

    @Override
    protected String getActionBarTitle() {
        return getString(R.string.KrossGramDebug);
    }

    @Override
    protected void onItemClick(View view, int position, float x, float y) {
        if (position == experimentalFlagRow) {
            boolean enabled = !KrossGramFeatureFlags.experimentalFeaturesEnabled();
            KrossGramFeatureFlags.setExperimentalFeaturesEnabled(enabled);
            ((TextCheckCell) view).setChecked(enabled);
        } else if (position == advancedExperimentsRow) {
            presentFragment(new NekoExperimentalSettingsActivity());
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
            switch (holder.getItemViewType()) {
                case TYPE_CHECK: {
                    TextCheckCell cell = (TextCheckCell) holder.itemView;
                    cell.setTextAndCheck(
                            getString(R.string.KrossGramExperimentalMaster),
                            KrossGramFeatureFlags.experimentalFeaturesEnabled(),
                            false
                    );
                    break;
                }
                case TYPE_TEXT: {
                    TextCell cell = (TextCell) holder.itemView;
                    cell.setTextAndIcon(
                            getString(R.string.KrossGramAdvancedExperiments),
                            R.drawable.msg_fave,
                            true
                    );
                    break;
                }
                case TYPE_INFO_PRIVACY: {
                    TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                    cell.setBackground(Theme.getThemedDrawable(
                            mContext,
                            R.drawable.greydivider,
                            Theme.key_windowBackgroundGrayShadow
                    ));
                    cell.setText(getString(R.string.KrossGramExperimentalInfo));
                    break;
                }
            }
        }

        @Override
        public int getItemViewType(int position) {
            if (position == experimentalFlagRow) {
                return TYPE_CHECK;
            } else if (position == experimentalInfoRow) {
                return TYPE_INFO_PRIVACY;
            }
            return TYPE_TEXT;
        }
    }
}
