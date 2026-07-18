package com.krossgram.settings;

import static org.telegram.messenger.LocaleController.getString;

import android.content.Context;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.telegram.messenger.R;
import org.telegram.messenger.BuildVars;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.TextCell;
import org.telegram.ui.Cells.TextInfoPrivacyCell;

import tw.nekomimi.nekogram.helpers.PasscodeHelper;
import tw.nekomimi.nekogram.settings.BaseNekoSettingsActivity;
import tw.nekomimi.nekogram.settings.GhostModeActivity;
import tw.nekomimi.nekogram.settings.NekoExperimentalSettingsActivity;
import tw.nekomimi.nekogram.settings.NekoPasscodeSettingsActivity;

/** Privacy-related KrossGram settings and links to proven local NagramX tools. */
public class KrossGramPrivacy extends BaseNekoSettingsActivity {

    private int ghostModeRow;
    private int passcodeRow;
    private int localHistoryRow;
    private int privacyInfoRow;

    @Override
    protected void updateRows() {
        super.updateRows();
        ghostModeRow = BuildVars.PUBLIC_DISTRIBUTION ? -1 : addRow();
        passcodeRow = PasscodeHelper.isSettingsHidden() ? -1 : addRow();
        localHistoryRow = BuildVars.PUBLIC_DISTRIBUTION ? -1 : addRow();
        privacyInfoRow = addRow();
    }

    @Override
    protected String getActionBarTitle() {
        return getString(R.string.KrossGramPrivacy);
    }

    @Override
    protected void onItemClick(View view, int position, float x, float y) {
        if (position == ghostModeRow) {
            presentFragment(new GhostModeActivity());
        } else if (position == passcodeRow) {
            presentFragment(new NekoPasscodeSettingsActivity());
        } else if (position == localHistoryRow) {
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
            if (holder.getItemViewType() == TYPE_TEXT) {
                TextCell cell = (TextCell) holder.itemView;
                if (position == ghostModeRow) {
                    cell.setTextAndIcon(getString(R.string.GhostMode), R.drawable.msg_permissions, true);
                } else if (position == passcodeRow) {
                    cell.setTextAndIcon(getString(R.string.PasscodeNeko), R.drawable.msg_permissions, true);
                } else if (position == localHistoryRow) {
                    cell.setTextAndIcon(getString(R.string.KrossGramLocalMessageHistory), R.drawable.msg_recent, true);
                }
            } else if (holder.getItemViewType() == TYPE_INFO_PRIVACY) {
                TextInfoPrivacyCell cell = (TextInfoPrivacyCell) holder.itemView;
                cell.setBackground(Theme.getThemedDrawable(
                        mContext,
                        R.drawable.greydivider,
                        Theme.key_windowBackgroundGrayShadow
                ));
                cell.setText(getString(R.string.KrossGramPrivacyInfo));
            }
        }

        @Override
        public int getItemViewType(int position) {
            return position == privacyInfoRow ? TYPE_INFO_PRIVACY : TYPE_TEXT;
        }
    }
}
